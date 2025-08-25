import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

public class MakerHelper {

  // Open and load yaml file with describe servers
  public static List<ServerGroup> serversLoader() {

    try {
      ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
      File file = new File("servers.yml");
      List<ServerGroup> serverGroups =
          mapper.readValue(
              file, mapper.getTypeFactory().constructCollectionType(List.class, ServerGroup.class));

      return serverGroups;

    } catch (IOException e) {
      System.err.println("Open YAML-file error: " + e.getMessage());
      e.printStackTrace();
      System.exit(1);
      return Collections.emptyList();
    }
  }

  public static String getPressed() {

    try {
      String preseedCfg =
          new String(
              Files.readAllBytes(
                  Paths.get(
                      "/Users/arsenmagomedov/Desktop/work/local/code/java/vm_creator/configs/preseed.cfg")),
              StandardCharsets.UTF_8);
      return preseedCfg;

    } catch (IOException e) {
      System.err.println("Open preseed.cfg error: " + e.getMessage());
      e.printStackTrace();
      System.exit(1);
      return null;
    }
  }
}
