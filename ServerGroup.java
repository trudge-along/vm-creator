import java.util.Iterator;
import java.util.List;

public class ServerGroup {
  private String group;
  private String user;
  private String key;
  private int port;
  private String ip;
  private List<Server> servers;

  public ServerGroup() {}

  public void setGroup(String group) {
    this.group = group;
  }

  public String getGroup() {
    return group;
  }

  public void setUser(String user) {
    this.user = user;
  }

  public String getUser() {
    return user;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public String getKey() {
    return key;
  }

  public void setPort(int port) {
    this.port = port;
  }

  public int getPort() {
    return port;
  }

  public void setIp(String ip) {
    this.ip = ip;
  }

  public String getIp() {
    return ip;
  }

  public void setServers(List<Server> servers) {
    this.servers = servers;
  }

  public List<Server> getServers() {
    return servers;
  }

  public void findExistServers(String[] remoteServers) {

    for (String remoteSrv : remoteServers) {
      Iterator<Server> iterator = servers.iterator();
      while (iterator.hasNext()) {
        Server wantedSrv = iterator.next();
        if (remoteSrv.equals(wantedSrv.getName())) {
          iterator.remove();
        }
      }
    }

    System.out.println("────────────────────────────────────────────────────");
    System.out.printf(" Server Group: %-38s \n", group);
    System.out.println("────────────────────────────────────────────────────");
    System.out.printf(" User: %-45s \n", user);
    System.out.printf(" IP:   %-45s \n", ip);
    System.out.printf(" Port: %-44d \n", port);
    System.out.println("────────────────────────────────────────────────────");
    System.out.println(" Plan make servers:                                 ");

    if (servers.isEmpty()) {
      System.out.println("  (No new servers)                                  ");
    } else {
      for (Server srv : servers) {
        System.out.printf(
            "  + %-22s | CPU: %-2s | RAM: %-6s MB \n", srv.getName(), srv.getCpu(), srv.getRam());
      }
    }

    System.out.println("────────────────────────────────────────────────────\n");
  }
}
