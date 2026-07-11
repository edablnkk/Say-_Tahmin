import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class main2 {

    private static int gizliSayi;
    private static int toplamSure = 60;
    private static long baslangic;
    private static Timer kronometre;

    private static JLabel bilgi;
    private static JLabel sure;
    private static JTextField tahminGiris;
    private static JButton buton;
    private static JLabel durum;

    public static void main(String[] args){
        Random random = new Random();
        gizliSayi = random.nextInt(100) + 1;

        JFrame pencere = new JFrame("Sayı Tahmin Etme Oyunu");
        pencere.setSize(700, 700);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pencere.setLayout(new GridLayout(6, 1, 10, 10));
        pencere.setLocationRelativeTo(null);

        bilgi = new JLabel("1 ile 100 arası bir sayı tuttuldu" , SwingConstants.CENTER);
        sure = new JLabel("Oyunu tamamlamak için süreniz: " + toplamSure , SwingConstants.CENTER);
        durum = new JLabel("Lütfen 1 ile 100 arası bir sayı söyleyiniz: " , SwingConstants.CENTER);

        tahminGiris = new JTextField();
        tahminGiris.setHorizontalAlignment(JTextField.CENTER);
        tahminGiris.setFont(new Font("Arial", Font.BOLD, 20));
        buton = new JButton("Tahmin Et");

        //###########################################################################
        bilgi.setFont(new Font("Arial", Font.BOLD, 20));
        durum.setFont(new Font("Arial", Font.BOLD, 20));
        sure.setFont(new Font("Arial", Font.BOLD, 20));
        buton.setFont(new Font("Arial", Font.BOLD, 15));
        //###########################################################################

        //###########################################################################
        buton.setPreferredSize(new Dimension(200, 50));
        JPanel butonKutu = new JPanel();
        butonKutu.add(buton);

        buton.setBorderPainted(true);
        buton.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, Color.BLACK));
        //###########################################################################

        //###########################################################################
        tahminGiris.setPreferredSize(new Dimension(200, 50));
        JPanel tahminKutu = new JPanel();
        tahminKutu.add(tahminGiris);
        //###########################################################################

        pencere.add(bilgi);
        pencere.add(sure);
        pencere.add(tahminKutu);
        pencere.add(butonKutu);
        pencere.add(durum);

         baslangic = System.currentTimeMillis();

         kronometre = new Timer(1000, new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 long suan = System.currentTimeMillis();
                 long gecenSure = (suan - baslangic) / 1000;
                 long kalanSure = toplamSure - gecenSure ;

                 if (gecenSure >= toplamSure){
                     kronometre.stop();
                     buton.setEnabled(false);
                     tahminGiris.setEnabled(false);

                     durum.setText("<html><center>SÜRENİZ DOLDU KAYBETTİNİZ!!! <br>SİSTEMİN TUTTUĞU SAYI: " + gizliSayi + "</center></html>");
                     durum.setForeground(Color.RED);;
                 }
             }
         });
         kronometre.start();

         buton.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 try {
                     int tahmin = Integer.parseInt(tahminGiris.getText().trim());

                     long suan = System.currentTimeMillis();
                     long gecenSure = (suan - baslangic) / 1000;
                     long kalanSure = toplamSure - gecenSure ;

                     if (tahmin == gizliSayi){
                         kronometre.stop();
                         buton.setEnabled(false);
                         tahminGiris.setEnabled(false);
                         durum.setText("DOĞRU TAHMİN KAZANDINIZ !!!");
                         durum.setForeground(Color.GREEN);
                     }

                     else if(tahmin < gizliSayi){
                         durum.setText("<html><center>DÜŞÜK! LÜTFEN DAHA YÜKSEK BİR TAHMİNDE BULUNUN !!! <br>Geçen Süre: " + gecenSure + "<br>Kalan Süre: " + kalanSure + "</html></center>");
                         durum.setForeground(Color.BLUE);
                     }

                     else {
                         durum.setText("<html><center>YÜKSEK! LÜTFEN DAHA YÜKSEK BİR TAHMİNDE BULUNUN !!! <br>Geçen Süre: " + gecenSure + "<br>Kalan Süre: " + kalanSure + "</html></center>");
                         durum.setForeground(Color.BLUE);
                     }

                     tahminGiris.setText("");
                     tahminGiris.requestFocus();
                 }
                 catch (NumberFormatException ex){
                     durum.setText("LÜTFEN SADECE GEÇERLİ BİR SAYI GİRİNİZ !!!");
                     durum.setForeground(Color.RED);
                 }
             }
         });
         pencere.setVisible(true);
    }

}