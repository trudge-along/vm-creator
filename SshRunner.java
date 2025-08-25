import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.List;
import org.apache.sshd.client.SshClient;
import org.apache.sshd.client.session.ClientSession;
import org.apache.sshd.common.config.keys.loader.*;
import org.apache.sshd.common.util.io.IoUtils;
import org.apache.sshd.common.util.security.SecurityUtils;
import org.apache.sshd.sftp.client.SftpClient;
import org.apache.sshd.sftp.client.SftpClientFactory;

public class SshRunner {
  private Path keyPath;
  private SshClient client;
  private KeyPairResourceLoader keyLoader;
  private ArrayList<KeyPair> keys;
  private ClientSession session;


  public SshRunner(List<ServerGroup> groups) {

    keys = new ArrayList<KeyPair>();
    for (ServerGroup group : groups) {
      setKeys(group);
    }
    setClinet();
    System.out.println("Private keys found: " + keys.size());
  }


  private void setKeys(ServerGroup serverGroup) {
    System.out.println("Load private keys");
    keyPath = FileSystems.getDefault().getPath(serverGroup.getKey());
    keyLoader = SecurityUtils.getKeyPairResourceParser();
    try {
      keys.addAll(keyLoader.loadKeyPairs(null, keyPath, null));
    } catch (IOException e) {
      e.printStackTrace();
    } catch (GeneralSecurityException e) {
      e.printStackTrace();
    }
  }

  private void setClinet() {
    client = SshClient.setUpDefaultClient();
    client.start();
  }



  public String exec(ServerGroup group, String command) {

    try (ClientSession session =
        client.connect(group.getUser(), group.getIp(), group.getPort()).verify(5000).getSession()) {
      for (KeyPair kp : keys) {
        session.addPublicKeyIdentity(kp);
      }
      session.auth().verify(5000);

      String cmdResult = session.executeRemoteCommand(command);
      return cmdResult;
    } catch (IOException e) {
      e.printStackTrace();
      return null;
    }
  }

  public void copyData(ServerGroup group, String data, String remotePath) throws Exception {

    try (ClientSession session =
        client.connect(group.getUser(), group.getIp(), group.getPort()).verify(5000).getSession()) {
      for (KeyPair kp : keys) {
        session.addPublicKeyIdentity(kp);
      }
      session.auth().verify(5000);

      SftpClient sftp = SftpClientFactory.instance().createSftpClient(session);
      byte[] bytes = data.getBytes(StandardCharsets.UTF_8);

      try (OutputStream out = sftp.write(remotePath)) {
        try (InputStream in = new ByteArrayInputStream(bytes)) {
          IoUtils.copy(in, out, bytes.length);
        }
      } catch (Exception e) {
        e.printStackTrace();
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
