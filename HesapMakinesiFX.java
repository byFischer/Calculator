import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HesapMakinesiFX extends Application {

    // Ekran (sonuclarin gosterildigi alan)
    private TextField ekran;

    // Hesaplama icin degiskenler
    private double sayi1 = 0;
    private double sayi2 = 0;
    private char islem = ' ';
    private boolean yeniSayi = true;

    @Override
    public void start(Stage pencere) {
        // Ana duzen (dikey)
        VBox anaPanel = new VBox(10);
        anaPanel.setPadding(new Insets(15));
        anaPanel.setAlignment(Pos.CENTER);
        anaPanel.setStyle("-fx-background-color: #f0f0f0;");

        // Ekran olustur
        ekran = new TextField("0");
        ekran.setFont(Font.font("Arial", 28));
        ekran.setAlignment(Pos.CENTER_RIGHT);
        ekran.setEditable(false);
        ekran.setPrefHeight(60);
        ekran.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 5;");

        // Buton paneli (grid)
        GridPane butonPanel = new GridPane();
        butonPanel.setHgap(8);
        butonPanel.setVgap(8);
        butonPanel.setAlignment(Pos.CENTER);

        // Butonlari olustur ve ekle
        // Satir 0: 7 8 9 ÷
        butonPanel.add(rakamButonuOlustur("7"), 0, 0);
        butonPanel.add(rakamButonuOlustur("8"), 1, 0);
        butonPanel.add(rakamButonuOlustur("9"), 2, 0);
        butonPanel.add(islemButonuOlustur("÷"), 3, 0);

        // Satir 1: 4 5 6 ×
        butonPanel.add(rakamButonuOlustur("4"), 0, 1);
        butonPanel.add(rakamButonuOlustur("5"), 1, 1);
        butonPanel.add(rakamButonuOlustur("6"), 2, 1);
        butonPanel.add(islemButonuOlustur("×"), 3, 1);

        // Satir 2: 1 2 3 -
        butonPanel.add(rakamButonuOlustur("1"), 0, 2);
        butonPanel.add(rakamButonuOlustur("2"), 1, 2);
        butonPanel.add(rakamButonuOlustur("3"), 2, 2);
        butonPanel.add(islemButonuOlustur("-"), 3, 2);

        // Satir 3: C 0 . +
        butonPanel.add(temizleButonuOlustur(), 0, 3);
        butonPanel.add(rakamButonuOlustur("0"), 1, 3);
        butonPanel.add(noktaButonuOlustur(), 2, 3);
        butonPanel.add(islemButonuOlustur("+"), 3, 3);

        // Esittir butonu (tum satiri kaplar)
        Button btnEsittir = new Button("=");
        btnEsittir.setFont(Font.font("Arial", 20));
        btnEsittir.setPrefSize(270, 50);
        btnEsittir.setStyle("-fx-background-color: #4285f4; -fx-text-fill: white; -fx-background-radius: 5;");
        btnEsittir.setOnAction(e -> esittirTiklandi());

        // Hover efekti
        btnEsittir.setOnMouseEntered(e -> btnEsittir.setStyle("-fx-background-color: #3367d6; -fx-text-fill: white; -fx-background-radius: 5;"));
        btnEsittir.setOnMouseExited(e -> btnEsittir.setStyle("-fx-background-color: #4285f4; -fx-text-fill: white; -fx-background-radius: 5;"));

        // Ana panele ekle
        anaPanel.getChildren().addAll(ekran, butonPanel, btnEsittir);

        // Sahne ve pencere ayarlari
        Scene sahne = new Scene(anaPanel, 300, 420);
        pencere.setTitle("Hesap Makinesi (JavaFX)");
        pencere.setScene(sahne);
        pencere.setResizable(false);
        pencere.show();
    }

    // Rakam butonu olustur
    private Button rakamButonuOlustur(String rakam) {
        Button btn = new Button(rakam);
        btn.setFont(Font.font("Arial", 18));
        btn.setPrefSize(60, 50);
        btn.setStyle("-fx-background-color: white; -fx-border-color: #ddd; -fx-background-radius: 5; -fx-border-radius: 5;");

        // Hover efekti
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #e8e8e8; -fx-border-color: #ddd; -fx-background-radius: 5; -fx-border-radius: 5;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: white; -fx-border-color: #ddd; -fx-background-radius: 5; -fx-border-radius: 5;"));

        btn.setOnAction(e -> rakamTiklandi(rakam));
        return btn;
    }

    // Islem butonu olustur
    private Button islemButonuOlustur(String sembol) {
        Button btn = new Button(sembol);
        btn.setFont(Font.font("Arial", 18));
        btn.setPrefSize(60, 50);
        btn.setStyle("-fx-background-color: #ff9500; -fx-text-fill: white; -fx-background-radius: 5;");

        // Hover efekti
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #e08600; -fx-text-fill: white; -fx-background-radius: 5;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #ff9500; -fx-text-fill: white; -fx-background-radius: 5;"));

        btn.setOnAction(e -> islemTiklandi(sembol));
        return btn;
    }

    // Temizle butonu olustur
    private Button temizleButonuOlustur() {
        Button btn = new Button("C");
        btn.setFont(Font.font("Arial", 18));
        btn.setPrefSize(60, 50);
        btn.setStyle("-fx-background-color: #ff3b30; -fx-text-fill: white; -fx-background-radius: 5;");

        // Hover efekti
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #d63029; -fx-text-fill: white; -fx-background-radius: 5;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #ff3b30; -fx-text-fill: white; -fx-background-radius: 5;"));

        btn.setOnAction(e -> temizle());
        return btn;
    }

    // Nokta butonu olustur
    private Button noktaButonuOlustur() {
        Button btn = new Button(".");
        btn.setFont(Font.font("Arial", 18));
        btn.setPrefSize(60, 50);
        btn.setStyle("-fx-background-color: white; -fx-border-color: #ddd; -fx-background-radius: 5; -fx-border-radius: 5;");

        // Hover efekti
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #e8e8e8; -fx-border-color: #ddd; -fx-background-radius: 5; -fx-border-radius: 5;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: white; -fx-border-color: #ddd; -fx-background-radius: 5; -fx-border-radius: 5;"));

        btn.setOnAction(e -> noktaTiklandi());
        return btn;
    }

    // Rakam butonuna tiklandiginda
    private void rakamTiklandi(String rakam) {
        if (yeniSayi) {
            ekran.setText(rakam);
            yeniSayi = false;
        } else {
            if (ekran.getText().equals("0")) {
                ekran.setText(rakam);
            } else {
                ekran.setText(ekran.getText() + rakam);
            }
        }
    }

    // Nokta butonuna tiklandiginda
    private void noktaTiklandi() {
        if (!ekran.getText().contains(".")) {
            ekran.setText(ekran.getText() + ".");
            yeniSayi = false;
        }
    }

    // Islem butonuna tiklandiginda
    private void islemTiklandi(String sembol) {
        sayi1 = Double.parseDouble(ekran.getText());
        if (sembol.equals("+")) islem = '+';
        else if (sembol.equals("-")) islem = '-';
        else if (sembol.equals("×")) islem = '*';
        else if (sembol.equals("÷")) islem = '/';
        yeniSayi = true;
    }

    // Esittir butonuna tiklandiginda
    private void esittirTiklandi() {
        sayi2 = Double.parseDouble(ekran.getText());
        double sonuc = hesapla(sayi1, sayi2, islem);

        // Sonucu ekranda goster
        if (sonuc == (int) sonuc) {
            ekran.setText(String.valueOf((int) sonuc));
        } else {
            ekran.setText(String.valueOf(sonuc));
        }

        yeniSayi = true;
    }

    // Temizle
    private void temizle() {
        ekran.setText("0");
        sayi1 = 0;
        sayi2 = 0;
        islem = ' ';
        yeniSayi = true;
    }

    // Hesaplama metodu
    private double hesapla(double a, double b, char operator) {
        switch (operator) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b != 0) {
                    return a / b;
                } else {
                    ekran.setText("Hata!");
                    return 0;
                }
            default:
                return b;
        }
    }

    // Ana metod - programi baslatir
    public static void main(String[] args) {
        launch(args);
    }
}
