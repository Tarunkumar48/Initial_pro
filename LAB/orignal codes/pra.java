// import java.awt.*; 
 
// public class pra { 
//     public static void main(String[] args) { 
//         Frame f = new Frame("Student Details"); 
//         Label l = new Label("Enter Name:"); 
//         TextField t = new TextField(); 
 
//         l.setBounds(50, 80, 100, 30); 
//         t.setBounds(160, 80, 150, 30); 
 
//         f.add(l); 
//         f.add(t); 
 
//         f.setSize(800, 250); 
//         f.setLayout(null); 
//         f.setVisible(true); 
//     } 
// }


class FirstThread extends Thread { 
public void run() { 
for (int i = 1; i <= 5; i++) 
System.out.println("First: " + i); 
} 
} 
class SecondThread extends Thread { 
public void run() { 
for (int i = 1; i <= 5; i++) 
System.out.println("Second: " + i); 
} 
} 
public class pra { 
public static void main(String[] args) { 
FirstThread t1 = new FirstThread(); 
SecondThread t2 = new SecondThread(); 
t1.start(); 
t2.start(); 
} 
}