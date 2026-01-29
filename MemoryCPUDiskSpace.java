import java.io.File;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

public class MemoryCPUDiskSpace {
    public static void main(String[] args) {
        OperatingSystemMXBean osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
        long totalPhysicalMemorySize = osBean.getTotalMemorySize();
        long freePhysicalMemorySize = osBean.getFreeMemorySize();
        long usedPhysicalMemorySize = totalPhysicalMemorySize - freePhysicalMemorySize;
        System.out.println("Total Physical Memory Size: " + formatSize(totalPhysicalMemorySize));
        System.out.println("Free Physical Memory Size: " + formatSize(freePhysicalMemorySize));
        System.out.println("Used Physical Memory Size: " + formatSize(usedPhysicalMemorySize));

        try {
            Thread.sleep(3000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        double cpuUsage = osBean.getProcessCpuLoad() * 100;
        System.out.println("CPU Usage:" + String.format("%.2f", cpuUsage) + "%");

        File file = new File("/");
        long totalSpace = file.getTotalSpace();
        long usableSpace = file.getUsableSpace();
        long freeSpace = totalSpace - usableSpace;
        System.out.println("Total Space: " + formatSize(totalSpace));
        System.out.println("Usable Space: " + formatSize(usableSpace));
        System.out.println("Free Space: " + formatSize(freeSpace));
    }

    private static String formatSize(long bytes) {
        double kb = bytes / 1024;
        double mb = kb / 1024;
        double gb = mb / 1024;

        if (gb >= 1) {
            return String.format("%.2f GB", gb);
        } else if (mb >= 1) {
            return String.format("%.2f MB", mb);
        } else if (kb >= 1) {
            return String.format("%.2f KB", kb);
        } else {
            return String.format("%d bytes", bytes);
        }
    }

}
