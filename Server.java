public class Server extends ServerGroup {

  private String name;
  private String cpu = "2";
  private String ram = "1024";
  private String ip;
  private String disk = "30";
  private String pool = "default";

  public void setName(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setCpu(String cpu) {
    this.cpu = cpu;
  }

  public String getCpu() {
    return cpu;
  }

  public void setRam(String ram) {
    this.ram = ram;
  }

  public String getRam() {
    return ram;
  }

  public void setDisk(String disk) {
    this.disk = disk;
  }

  public String getDisk() {
    return disk;
  }

  public void setPool(String pool) {
    this.pool = pool;
  }

  public String getPool() {
    return pool;
  }

  public String installCmd() {
    String vmName = this.getName();
    String vmCpu = this.getCpu();
    String vmRam = this.getRam();
    String vmDisk = this.getDisk();
    String storagePool = this.getPool();

    return String.format(
        "sudo virt-install --connect=qemu:///system --name=%s --ram=%s --vcpus=%s --disk"
            + " pool=%s,size=%s,bus=virtio,format=qcow2 --initrd-inject=/tmp/preseed.cfg --location"
            + " /iso/debian-12.6.0-amd64.iso --os-variant debian11 --network bridge=br0 --graphics"
            + " none --extra-args=\"ks=file:/preseed.cfg\" --check all=off --noautoconsole"
            + " --extra-args='auto=true hostname=%s domain=%s console=tty0 console=ttyS0,115200n8"
            + " serial'",
        vmName, vmRam, vmCpu, storagePool, vmDisk, vmName, vmName);
  }
}
