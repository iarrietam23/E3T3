package app;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AplikazioKontrolagilua {

    // Pantailako elementuak (FXML-arekin lotuta)
    @FXML
    private TextField izena;
    @FXML
    private TextArea oharrak;
    @FXML
    private PasswordField pasahitza;
    @FXML
    private ComboBox<Herria> herriaZerrenda;
    @FXML
    private ChoiceBox<String> sexuaAukera;
    @FXML
    private CheckBox adosKontrola;
    @FXML
    private RadioButton r1, r2, r3;

    // RadioButtoiak taldekatzeko
    private ToggleGroup optionGroup = new ToggleGroup();
    private Herria aukeratutakoa;

    @FXML
    public void initialize() {
        // Herrien zerrenda kargatu
        herriaZerrenda.getItems().addAll(
            aukeratutakoa = new Herria(1, "Bilbo"),
            new Herria(2, "Gasteiz"),
            new Herria(3, "Donostia")
        );
        
        // Hasierako herria aukeratu
        herriaZerrenda.setValue(aukeratutakoa);

        // Sexu aukerak gehitu
        sexuaAukera.getItems().addAll("Gizona", "Emakumea", "Bestea");

        // RadioButton-ak talde berean sartu
        r1.setToggleGroup(optionGroup);
        r2.setToggleGroup(optionGroup);
        r3.setToggleGroup(optionGroup);
    }

    @FXML
    private void garbitu() {
        // Testu eremuak ezabatu
        izena.clear();
        oharrak.clear();
        pasahitza.clear();
        
        // Aukerak reset-atu
        herriaZerrenda.getSelectionModel().clearSelection();
        sexuaAukera.getSelectionModel().clearSelection();
        adosKontrola.setSelected(false);
        optionGroup.selectToggle(null);
    }

    @FXML
    private void bidali() {
        // Kontsolatik datuak erakutsi
        System.out.println("Izena: " + izena.getText());
        System.out.println("Oharrak: " + oharrak.getText());
        System.out.println("Pasahitza: " + pasahitza.getText());
        
        if (herriaZerrenda.getValue() != null) {
            System.out.println("Herria (ID): " + herriaZerrenda.getValue().getId());
        }
        
        System.out.println("Sexua: " + sexuaAukera.getValue());
        System.out.println("Ados nago: " + adosKontrola.isSelected());
        
        // Zein RadioButton dagoen aukeratuta ikusi
        RadioButton selected = (RadioButton) optionGroup.getSelectedToggle();
        if (selected != null) {
            System.out.println("Aukera: " + selected.getText());
        } else {
            System.out.println("Ez da aukerarik hautatu");
        }
    }
}
