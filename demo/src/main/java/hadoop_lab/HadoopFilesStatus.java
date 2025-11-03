package hadoop_lab;

import java.io.IOException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.BlockLocation;

public class HadoopFilesStatus {
    public static void main(String[] args) {
        Configuration conf = new Configuration();
        FileSystem fs;

        try {
            fs = FileSystem.get(conf);
            Path filepath = new Path("/user/root/input/purchases.txt");

            // Vérifie si le fichier existe
            if (!fs.exists(filepath)) {
                System.out.println("File does not exist");
                System.exit(1);
            }

            // Récupère les informations sur le fichier
            FileStatus status = fs.getFileStatus(filepath);

            System.out.println("File Name: " + filepath.getName());
            System.out.println("File Size: " + status.getLen() + " bytes");
            System.out.println("File Owner: " + status.getOwner());
            System.out.println("File Permission: " + status.getPermission());
            System.out.println("File Replication: " + status.getReplication());
            System.out.println("File Block Size: " + status.getBlockSize());

            // Informations sur les blocs
            BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
            for (BlockLocation blockLocation : blockLocations) {
                String[] hosts = blockLocation.getHosts();
                System.out.println("Block offset: " + blockLocation.getOffset());
                System.out.println("Block length: " + blockLocation.getLength());
                System.out.print("Block hosts: ");
                for (String host : hosts) {
                    System.out.print(host + " ");
                }
                System.out.println();
            }

            // Renommer le fichier
            Path newPath = new Path("/user/root/input/achats.txt");
            if (fs.rename(filepath, newPath)) {
                System.out.println("File renamed successfully to achats.txt");
            } else {
                System.out.println("File rename failed");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
