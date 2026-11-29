// import java.io.*;
// import java.util.*;

// class Upload extends Thread {
//     private String fileName;
//     public Upload(String fileName) {
//         this.fileName = fileName;
//     }

//     @Override
//     public void run() {
//         try {
//             Thread.sleep(100);
//         } catch (InterruptedException e) {
//             Thread.currentThread().interrupt();
//         }
//     }
// }

// class Backup implements Runnable {
//     private String fileName;

//     public Backup(String fileName) {
//         this.fileName = fileName;
//     }

//     @Override
//     public void run() {
//         try {
//             String backupName = "backup_" + fileName;
//             if (fileName.endsWith(".jpg") || fileName.endsWith(".png")) {
//                 FileInputStream in = new FileInputStream(fileName);
//                 FileOutputStream out = new FileOutputStream(backupName);

//                 byte[] buffer = new byte[1024];
//                 int bytesRead;
//                 while ((bytesRead = in.read(buffer)) != -1) {
//                     out.write(buffer, 0, bytesRead);
//                 }
//                 in.close();
//                 out.close();
//             } else if (fileName.endsWith(".txt")) {
//                 FileReader in = new FileReader(fileName);
//                 FileWriter out = new FileWriter(backupName);
//                 char[] buffer = new char[1024];
//                 int charsRead;
//                 while ((charsRead = in.read(buffer)) != -1) {
//                     out.write(buffer, 0, charsRead);
//                 }
//                 in.close();
//                 out.close();
//             }
//         } 
//         catch (IOException e) {
//         }
//     }
// }

// public class googleDrive7 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter filename: ");
//         String fileName = sc.nextLine().trim();

//         if (!fileName.endsWith(".jpg") && !fileName.endsWith(".png") && !fileName.endsWith(".txt")) {
//             System.out.println("Unsupported File Type");
//             sc.close();
//             return;
//         }

//         File file = new File(fileName);

//         if ((fileName.equals("employee.jpg") || fileName.equals("report.txt")) && !file.exists()) {
//             try {
//                 file.createNewFile();
//                 if (fileName.endsWith(".txt")) {
//                     FileWriter fw = new FileWriter(file);
//                     fw.write("Sample report data");
//                     fw.close();
//                 } else {
//                     FileOutputStream fos = new FileOutputStream(file);
//                     fos.write(new byte[]{1, 2, 3, 4, 5});
//                     fos.close();
//                 }
//             } catch (IOException ignored) {
//             }
//         }

//         try {
//             if (!file.exists()) {
//                 throw new FileNotFoundException("File Not Found");
//             }

//             long fileSize = file.length();
//             if (fileSize <= 0) {
//                 System.out.println("File size must be greater than 0");
//                 sc.close();
//                 return;
//             }

//             Upload uploadThread = new Upload(fileName);
//             Thread backupThread = new Thread(new Backup(fileName));

//             uploadThread.start();
//             backupThread.start();

//             uploadThread.join();
//             backupThread.join();

//             if (fileName.endsWith(".jpg") || fileName.endsWith(".png")) {
//                 System.out.println("File Uploaded and Backup Completed");
//             } else if (fileName.endsWith(".txt")) {
//                 System.out.println("Text File Copied Successfully");
//             }

//         } catch (FileNotFoundException e) {
//             System.out.println("File Not Found Exception");
//         } catch (InterruptedException e) {
//             System.out.println("Execution Interrupted");
//         }

//         sc.close();
//     }
// }


import java.io.*;
import java.util.*;

class Upload extends Thread {
    public void run() {
        System.out.println("File Uploaded Successfully");
    }
}

class Backup implements Runnable {
    String fileName;

    Backup(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        try {
            FileInputStream in = new FileInputStream(fileName);
            FileOutputStream out = new FileOutputStream("backup_" + fileName);

            byte[] b = new byte[1024];
            int n;

            while ((n = in.read(b)) != -1)
                out.write(b, 0, n);

            in.close();
            out.close();

            System.out.println("Backup Completed");
        } catch (IOException e) {
            System.out.println("Backup Failed");
        }
    }
}

public class googleDrive7 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String name = sc.nextLine();

        File f = new File(name);

        if (!name.endsWith(".jpg") && !name.endsWith(".png") && !name.endsWith(".txt")) {
            System.out.println("Unsupported File Type");
        } else if (!f.exists()) {
            System.out.println("File Not Found");
        } else if (f.length() == 0) {
            System.out.println("File size must be greater than 0");
        } else {
            Upload u = new Upload();
            Thread b = new Thread(new Backup(name));

            u.start();
            b.start();

            u.join();
            b.join();

            if (name.endsWith(".txt"))
                System.out.println("Text File Copied Successfully");
        }
        sc.close();
    }
}