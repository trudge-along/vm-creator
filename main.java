import java.util.List;

class ServerMaker {

  public static void main(String[] args) throws Exception {

    List<ServerGroup> groups = MakerHelper.serversLoader();
    String pressedCfg = MakerHelper.getPressed();

    SshRunner sshRunner = new SshRunner(groups); // Load private keys

    System.out.print("\n");

    for (ServerGroup group : groups) {

      group.findExistServers(sshRunner.exec(group, "sudo virsh list --all --name").split("\\n"));

      for (Server wantedSrv : group.getServers()) {
        String preseedCfg = pressedCfg.replace("$IP_ADDR", wantedSrv.getIp());
        sshRunner.copyData(group, preseedCfg, "/tmp/preseed.cfg");
        sshRunner.exec(group, wantedSrv.installCmd());
      }
    }
  }
}
