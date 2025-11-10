import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.event.*;
import javafx.collections.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

/**
 *
 * Beschreibung
 *
 * @version 1.0 vom 07.11.2021
 * @author 
 */

public class GUI extends Application
{
    // Anfang Attribute
    private Label lLaengedesArrays = new Label();
    private TextField tfLaengedesArrays = new TextField();
    private Label lVorsortierung = new Label();
    private ObservableList<String> cbVorsortierungObservableList = 
        FXCollections.observableArrayList();
    private ChoiceBox cbVorsortierung = new ChoiceBox();
    private Button bArrayerzeugen = new Button();
    private Label lSuchalgorithmus = new Label();
    private ChoiceBox cbSuchalgorithmus = new ChoiceBox();
    private ObservableList<String> cbSuchalgorithmusObservableList = 
        FXCollections.observableArrayList();
    private TextField tfSuchen = new TextField();
    private Button bSuchen = new Button();
    private Label lSortieralgorithmus1 = new Label();
    private ChoiceBox cbSortieralgorithmus = new ChoiceBox();
    private ObservableList<String> cbSortieralgorithmusObservableList = 
        FXCollections.observableArrayList();
    private Button bSortieren = new Button();
    private Button bAusgabedesArrays = new Button();
    private TextArea taAusgabe = new TextArea();
    private SuchenSortierenControl suchSort = new SuchenSortierenControl();
    // Ende Attribute

    public void start(Stage primaryStage)
    { 
        Pane root = new Pane();
        Scene scene = new Scene(root, 800, 540);
        // Anfang Komponenten

        lLaengedesArrays.setLayoutX(25);
        lLaengedesArrays.setLayoutY(25);
        lLaengedesArrays.setPrefHeight(25);
        lLaengedesArrays.setPrefWidth(200);
        lLaengedesArrays.setText("Länge des Arrays:");
        root.getChildren().add(lLaengedesArrays);

        tfLaengedesArrays.setLayoutX(180);
        tfLaengedesArrays.setLayoutY(25);
        tfLaengedesArrays.setPrefHeight(25);
        tfLaengedesArrays.setPrefWidth(180);
        // force the field to be numeric only
        tfLaengedesArrays.textProperty().addListener(new ChangeListener<String>()
            {
                @Override
                public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue)
                {
                    if (!newValue.matches("\\d*")) {
                        tfLaengedesArrays.setText(newValue.replaceAll("[^\\d]", ""));
                    }
                }
            });
        tfLaengedesArrays.setText("10");
        root.getChildren().add(tfLaengedesArrays);

        lVorsortierung.setLayoutX(25);
        lVorsortierung.setLayoutY(75);
        lVorsortierung.setPrefHeight(25);
        lVorsortierung.setPrefWidth(200);
        lVorsortierung.setText("Vorsortierung:");
        root.getChildren().add(lVorsortierung);

        cbVorsortierung.setLayoutX(180);
        cbVorsortierung.setLayoutY(75);
        cbVorsortierung.setPrefHeight(25);
        cbVorsortierung.setPrefWidth(180);
        cbVorsortierung.setItems(cbVorsortierungObservableList);
        cbVorsortierungObservableList.add("zufällig");
        cbVorsortierungObservableList.add("sortiert");
        cbVorsortierungObservableList.add("rückwärts");
        cbVorsortierung.getSelectionModel().selectFirst();
        root.getChildren().add(cbVorsortierung);

        bArrayerzeugen.setLayoutX(25);
        bArrayerzeugen.setLayoutY(120);
        bArrayerzeugen.setPrefHeight(50);
        bArrayerzeugen.setPrefWidth(340);
        bArrayerzeugen.setOnAction(
            (event) -> {bArrayerzeugen_Action(event);} 
        );
        bArrayerzeugen.setText("Array erzeugen");
        root.getChildren().add(bArrayerzeugen);

        lSuchalgorithmus.setLayoutX(25);
        lSuchalgorithmus.setLayoutY(200);
        lSuchalgorithmus.setPrefHeight(25);
        lSuchalgorithmus.setPrefWidth(200);
        lSuchalgorithmus.setText("Suchalgorithmus:");
        root.getChildren().add(lSuchalgorithmus);

        cbSuchalgorithmus.setLayoutX(180);
        cbSuchalgorithmus.setLayoutY(200);
        cbSuchalgorithmus.setPrefHeight(25);
        cbSuchalgorithmus.setPrefWidth(180);
        cbSuchalgorithmus.setItems(cbSuchalgorithmusObservableList);
        cbSuchalgorithmusObservableList.add("Linear Search");
        cbSuchalgorithmusObservableList.add("Binary Search");
        cbSuchalgorithmus.getSelectionModel().selectFirst();
        root.getChildren().add(cbSuchalgorithmus);

        tfSuchen.setLayoutX(25);
        tfSuchen.setLayoutY(250);
        tfSuchen.setPrefHeight(25);
        tfSuchen.setPrefWidth(54);
        tfSuchen.textProperty().addListener(new ChangeListener<String>()
            {
                @Override
                public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue)
                {
                    if (!newValue.matches("\\d*")) {
                        tfSuchen.setText(newValue.replaceAll("[^\\d]", ""));
                    }
                }
            });
        tfSuchen.setText("42");
        root.getChildren().add(tfSuchen);

        bSuchen.setLayoutX(125);
        bSuchen.setLayoutY(250);
        bSuchen.setPrefHeight(50);
        bSuchen.setPrefWidth(235);
        bSuchen.setOnAction(
            (event) -> {bSuchen_Action(event);} 
        );
        bSuchen.setText("Suchen");
        root.getChildren().add(bSuchen);

        lSortieralgorithmus1.setLayoutX(25);
        lSortieralgorithmus1.setLayoutY(330);
        lSortieralgorithmus1.setPrefHeight(25);
        lSortieralgorithmus1.setPrefWidth(200);
        lSortieralgorithmus1.setText("Sortieralgorithmus:");

        root.getChildren().add(lSortieralgorithmus1);
        cbSortieralgorithmus.setLayoutX(180);
        cbSortieralgorithmus.setLayoutY(330);
        cbSortieralgorithmus.setPrefHeight(20);
        cbSortieralgorithmus.setPrefWidth(180);
        cbSortieralgorithmus.setItems(cbSortieralgorithmusObservableList);
        cbSortieralgorithmusObservableList.add("InsertionSort");
        cbSortieralgorithmusObservableList.add("SelectionSort");
        cbSortieralgorithmusObservableList.add("BubbleSort");
        cbSortieralgorithmusObservableList.add("ShellSort");
        cbSortieralgorithmusObservableList.add("HeapSort");
        cbSortieralgorithmusObservableList.add("QuickSort");
        cbSortieralgorithmusObservableList.add("MergeSort");
        cbSortieralgorithmusObservableList.add("DistributionSort");
        cbSortieralgorithmusObservableList.add("BogoSort");
        cbSortieralgorithmusObservableList.add("CombSort");
        cbSortieralgorithmus.getSelectionModel().selectFirst();
        root.getChildren().add(cbSortieralgorithmus);

        bSortieren.setLayoutX(25);
        bSortieren.setLayoutY(380);
        bSortieren.setPrefHeight(50);
        bSortieren.setPrefWidth(340);
        bSortieren.setOnAction(
            (event) -> {bSortieren_Action(event);} 
        );
        bSortieren.setText("Sortieren");
        root.getChildren().add(bSortieren);

        bAusgabedesArrays.setLayoutX(25);
        bAusgabedesArrays.setLayoutY(450);
        bAusgabedesArrays.setPrefHeight(50);
        bAusgabedesArrays.setPrefWidth(340);
        bAusgabedesArrays.setOnAction(
            (event) -> {bAusgabedesArrays_Action(event);} 
        );
        bAusgabedesArrays.setText("Ausgabe des Arrays");
        root.getChildren().add(bAusgabedesArrays);

        taAusgabe.setLayoutX(385);
        taAusgabe.setLayoutY(25);
        taAusgabe.setPrefHeight(480);
        taAusgabe.setPrefWidth(385);
        taAusgabe.setWrapText(true);
        root.getChildren().add(taAusgabe);
        // Ende Komponenten

        primaryStage.setOnCloseRequest(e -> System.exit(0));
        primaryStage.setTitle("GUI");
        primaryStage.setScene(scene);
        primaryStage.show();
    } // end of public GUI

    // Anfang Methoden

    public static void main(String[] args)
    {
        launch(args);
    } // end of main

    public void bArrayerzeugen_Action(Event evt)
    {
        int laenge = Integer.parseInt(tfLaengedesArrays.getText());
        String sortierung = cbVorsortierung.getValue().toString();
        taAusgabe.appendText(suchSort.arrayErzeugen(laenge, sortierung));    
    } // end of bArrayerzeugen_Action

    public void bSuchen_Action(Event evt)
    {
        int gesucht = Integer.parseInt(tfSuchen.getText());
        String suchalgorithmus = cbSuchalgorithmus.getValue().toString();
        taAusgabe.appendText(suchSort.suchen(gesucht, suchalgorithmus));
    } // end of bSuchen_Action

    public void bSortieren_Action(Event evt)
    {
        String sortieralgorithmus = cbSortieralgorithmus.getValue().toString();
        taAusgabe.appendText(suchSort.sortieren(sortieralgorithmus));
    } // end of bSortieren_Action

    public void bAusgabedesArrays_Action(Event evt)
    {
        taAusgabe.appendText(suchSort.arrayAusgabe());
    } // end of bAusgabedesArrays_Action

    // Ende Methoden
} // end of class GUI

