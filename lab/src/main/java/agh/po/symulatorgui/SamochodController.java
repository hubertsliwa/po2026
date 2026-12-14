package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {
    // Samochód
    @FXML
    private TextField modelTextField;
    @FXML private TextField nrRejTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // Skrzynia biegów
    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;
    @FXML private Button biegUpButton;
    @FXML private Button biegDownButton;

    // Silnik
    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button gazUpButton;
    @FXML private Button gazDownButton;

    // Sprzęgło
    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField sprzegloStanTextField;
    @FXML private Button sprzegloPressButton;
    @FXML private Button sprzegloReleaseButton;

    // Lista samochodów i mapa
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private Samochod samochod = new Samochod("Honda Civic", "CB 1920P", "180", "Silnik 1.4 75KM",new);

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Włącz");
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Wyłącz");
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
            System.out.println("Bieg w górę");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
            System.out.println("Bieg w dół");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void onGasUpButton() {
        samochod.getSilnik().zwiekszObroty();
        System.out.println("Gaz +");
    }

    @FXML
    private void onGasDownButton() {
        samochod.getSilnik().zmniejszObroty();
        System.out.println("Gaz -");
    }

    @FXML
    private void onClutchPressButton() {
        samochod.getSprzeglo().wcisnij();
        System.out.println("Sprzęgło wciśnięte");
    }

    @FXML
    private void onClutchReleaseButton() {
        samochod.getSprzeglo().zwolnij();
        System.out.println("Sprzęgło zwolnione");
    }
}