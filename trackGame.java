package com.example.demo1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class trackGame extends Application {

    private static final int startingLives = 3;
    private List<question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int lives = startingLives;
    private Label scoreLabel;
    private Label livesLabel;
    private Label questionLabel;
    private Label tryAgain;
    private ImageView imageView;
    private VBox optionsBox;
    private Button restartButton;

    @Override
    public void start(Stage stage) {
        //scores and lives labels to change for each question
        scoreLabel = new Label("Score: 0");
        scoreLabel.setFont(Font.font("DIN Condensed", FontWeight.BOLD, 20));
        livesLabel = new Label("Lives: " + startingLives);
        livesLabel.setFont(Font.font("DIN Condensed", FontWeight.BOLD, 20));

        //hBox to space everything
        HBox topBar = new HBox(50, scoreLabel, livesLabel);
        topBar.setAlignment(Pos.CENTER);

        //displays the track image
        imageView = new ImageView();
        imageView.setFitWidth(320);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);

        //question properties
        questionLabel = new Label();
        questionLabel.setFont(Font.font("DIN Condensed", FontWeight.BOLD, 20));
        questionLabel.setAlignment(Pos.CENTER);

        //makes a try again label visible when wrong answer is clicked
        tryAgain = new Label();
        tryAgain.setFont(Font.font("DIN Condensed", FontWeight.BOLD, 20));
        tryAgain.setVisible(false);
        tryAgain.setAlignment(Pos.CENTER);

        //vBox for the multiple choice options
        optionsBox = new VBox(10);
        optionsBox.setAlignment(Pos.CENTER);
        optionsBox.setMaxWidth(350);

        //restart button when user runs out of lives
        restartButton = new Button("Play Again");
        restartButton.setFont(Font.font("DIN Condensed", FontWeight.BOLD, 18));
        restartButton.setStyle("-fx-background-color: teal; -fx-text-fill: white; -fx-padding: 10 20;");
        restartButton.setVisible(false);
        restartButton.setOnAction(e -> startNewGame());

        //group everything into the scene
        VBox root = new VBox(5, topBar, imageView, questionLabel, optionsBox, tryAgain, restartButton);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: white");
        startNewGame();
        Scene scene = new Scene(root, 550, 560);
        stage.setTitle("Formula 1 Track Quiz");
        stage.setScene(scene);
        stage.show();
    }

    private void startNewGame() {
       //properties to start the game
        score = 0;
        lives = startingLives;
        currentQuestionIndex = 0;
        restartButton.setVisible(false);
        tryAgain.setVisible(false);
        optionsBox.setVisible(true);
        imageView.setVisible(true);

        //shuffles the question options
        loadQuestions();
        Collections.shuffle(questions);
        updateHUD();
        showCurrentQuestion();
    }

    private void loadQuestions() {
        //all the questions and multiple choice options, using the questions class
        questions = new ArrayList<>();
        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/adelaide.png",
                "Adelaide Street Circuit, Australia",
                Arrays.asList("Adelaide Street Circuit, Australia", "Shanghai International Circuit, China",
                "Lusail International Circuit, Qatar", "Circuito de Monsanto, Portugal")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/ain-diab.png",
                "Ain-Diab Circuit, Morocco",
                Arrays.asList("Ain-Diab Circuit, Morocco", "Autodromo Oscar y Juan Galvez, Argentina",
                "Caesars Palace, United States", "Circuit Paul Ricard, France")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/aintree.png",
                "Aintree Motor Racing Circuit, United Kingdom",
                Arrays.asList("Aintree Motor Racing Circuit, United Kingdom", "Kyalami, South Africa",
                "Hungaroring, Hungary", "Ain-Diab Circuit, Morocco")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/albertpark.png",
                "Albert Park Circuit, Australia",
                Arrays.asList("Albert Park Circuit, Australia", "Valencia Street Circuit, Spain",
                "Montjuïc Circuit, Spain", "Jeddah Corniche Circuit, Saudi Arabia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/algarve.png",
                "Algarve International Circuit, Portugal",
                Arrays.asList("Algarve International Circuit, Portugal", "Mosport Park, Canada",
                "Suzuka International Racing Course, Japan", "AVUS, Germany")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/anderstorp.png",
                "Anderstorp, Sweden",
                Arrays.asList("Anderstorp, Sweden", "Aintree Motor Racing Circuit, United Kingdom",
                "East London-Prince George, South Africa", "Indianapolis Motor Speedway, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/estoril.png",
                "Autódromo do Estoril, Portugal",
                Arrays.asList("Autódromo do Estoril, Portugal", "AVUS, Germany",
                "Circuit Gilles-Villeneuve, Canada", "Jeddah Corniche Circuit, Saudi Arabia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/hermanosrodriguez.png",
                "Autódromo Hermanos Rodríguez, Mexico",
                Arrays.asList("Autódromo Hermanos Rodríguez, Mexico", "Autodromo José Carlos Pace, Brazil",
                "Algarve International Circuit, Portugal", "Albert Park Circuit, Australia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/riodejaneiro.png",
                "Autódromo Internacional do Rio de Janeiro, Brazil",
                Arrays.asList("Autódromo Internacional do Rio de Janeiro, Brazil", "Albert Park Circuit, Australia",
                "Phoenix Street Circuit, United States", "Circuit Mont-Tremblant, Canada")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/mugello.png",
                "Autodromo Internazionale del Mugello, Italy",
                Arrays.asList("Autodromo Internazionale del Mugello, Italy", "Circuit Bremgarten, Switzerland",
                "Circuit de Nevers Magny-Cours, France", "Circuit de Pedralbes, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/imola.png",
                "Autodromo Internazionale Enzo e Dino Ferrari, Italy",
                Arrays.asList("Autodromo Internazionale Enzo e Dino Ferrari, Italy", "Donington Park, United Kingdom",
                "Adelaide Street Circuit, Australia", "Circuit Zolder, Belgium")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/interlagos.png",
                "Autodromo José Carlos Pace, Brazil",
                Arrays.asList("Autodromo José Carlos Pace, Brazil", "Miami International Autodrome, United States",
                "Phoenix Street Circuit, United States", "Ain-Diab Circuit, Morocco")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/monza.png",
                "Autodromo Nazionale di Monza, Italy",
                Arrays.asList("Autodromo Nazionale di Monza, Italy", "Watkins Glen, United States",
                "Buddh International Circuit, India", "Brands Hatch, United Kingdom")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/oscarjuan.png",
                "Autodromo Oscar y Juan Galvez, Argentina",
                Arrays.asList("Autodromo Oscar y Juan Galvez, Argentina", "Buddh International Circuit, India",
                "Circuito del Jarama, Spain", "Sebring, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/avus.png",
                "AVUS, Germany",
                Arrays.asList("AVUS, Germany", "Circuit de Pedralbes, Spain",
                "Circuit de Nevers Magny-Cours, France", "Circuito da Boavista, Portugal")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/bahrain.png",
                "Bahrain International Circuit, Bahrain",
                Arrays.asList("Bahrain International Circuit, Bahrain", "Pescara Circuit, Italy",
                "Donington Park, United Kingdom", "Buddh International Circuit, India")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/baku.png",
                "Baku City Circuit, Azerbaijan",
                Arrays.asList("Baku City Circuit, Azerbaijan", "Circuit de Pedralbes, Spain",
                "Hockenheimring, Germany", "Roven-Les-Essarts, France")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/brandshatch.png",
                "Brands Hatch, United Kingdom",
                Arrays.asList("Brands Hatch, United Kingdom", "Bugatti Au Mans, France",
                "Indianapolis Motor Speedway, United States", "Mosport Park, Canada")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/buddh.png",
                "Buddh international Circuit, India",
                Arrays.asList("Buddh international Circuit, India", "Hockenheimring, Germany",
                "Kyalami, South Africa", "Circuito del Jarama, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/bugatti.png",
                "Bugatti Au Mans, France",
                Arrays.asList("Bugatti Au Mans, France", "Algarve International Circuit, Portugal",
                "Circuit of The Americas, United States", "Riverside International Raceway, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/caesars.png",
                "Caesars Palace, United States",
                Arrays.asList("Caesars Palace, United States", "Circuito de Madring, Spain",
                "Kyalami, South Africa", "Albert Park Circuit, Australia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/bremgarten.png",
                "Circuit Bremgarten, Switzerland",
                Arrays.asList("Circuit Bremgarten, Switzerland", "Autódromo Internacional do Rio de Janeiro, Brazil",
                "Buddh International Circuit, India", "Algarve International Circuit, Portugal")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/barcelona.png",
                "Circuit de Barcelona-Catalunya, Spain",
                Arrays.asList("Circuit de Barcelona-Catalunya, Spain", "Hockenheimring, Germany",
                "Autódromo do Estoril, Portugal", "Caesars Palace, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/charade.png",
                "Circuit de Charade, France",
                Arrays.asList("Circuit de Charade, France", "Red Bull Ring, Austria",
                "Yas Marina Circuit, United Arab Emirates", "Circuit Gilles-Villeneuve, Canada")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/monaco.png",
                "Circuit de Monaco, Monaco",
                Arrays.asList("Circuit de Monaco, Monaco", "Ain-Diab Circuit, Morocco",
                "Yas Marins Circuit, United Arab Emirates", "Autódromo do Estoril, Portugal")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/nevers.png",
                "Circuit de Nevers Magny-Cours, France",
                Arrays.asList("Circuit de Nevers Magny-Cours, France", "Aintree Motor Racing Circuit, United Kingdom",
                "Circuit Mont-Tremblant, Canada", "Autodromo Internazionale del Mugello, Italy")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/pedralbes.png",
                "Circuit de Pedralbes, Spain",
                Arrays.asList("Circuit de Pedralbes, Spain", "Circuito de Madring, Spain",
                "Detroit Street Circuit, United States", "AVUS, Germany")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/reims-gueux.png",
                "Circuit de Reims-Gueux, France",
                Arrays.asList("Circuit de Reims-Gueux, France", "Nivelles-Baulers, Belgium",
                "AVUS, Germany", "Valencia Street Circuit, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/spa.png",
                "Circuit de Spa-Francorchamps, Belgium",
                Arrays.asList("Circuit de Spa-Francorchamps, Belgium", "Riverside International Raceway, United States",
                "Circuit de Nevers Magny-Cours, France", "Detroit Street Circuit, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/dijon.png",
                "Circuit Dijon-Prenois, France",
                Arrays.asList("Circuit Dijon-Prenois, France", "Hockenheimring, Germany",
                "Roven-Les-Essarts, France", "Circuit Mont-Tremblant, Canada")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/gilles-villeneuve.png",
                "Circuit Gilles-Villeneuve, Canada",
                Arrays.asList("Circuit Gilles-Villeneuve, Canada", "Autodromo Nazionale di Monza, Italy",
                "East London-Prince George, South Africa", "Circuit de Monaco, Monaco")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/mont-tremblant.png",
                "Circuit Mont-Tremblant, Canada",
                Arrays.asList("Circuit Mont-Tremblant, Canada", "Watkins Glen, United States",
                "Roven-Les-Essarts, France", "Detroit Street Circuit, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/cota.png",
                "Circuit of The Americas, United States",
                Arrays.asList("Circuit of The Americas, United States", "Detroit Street Circuit, United States",
                "Long Beach, United States", "Circuit Zolder, Belgium")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/paulricard.png",
                "Circuit Paul Ricard, France",
                Arrays.asList("Circuit Paul Ricard, France", "Circuit Mont-Tremblant, Canada",
                "Bahrain International Circuit, Bahrain", "Las Vegas Strip Circuit, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/zandvoort.png",
                "Circuit Zandvoort, Netherlands",
                Arrays.asList("Circuit Zandvoort, Netherlands", "Anderstorp, Sweden",
                "Circuit de Pedralbes, Spain", "Donington Park, United Kingdom")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/zolder.png",
                "Circuit Zolder, Belgium",
                Arrays.asList("Circuit Zolder, Belgium", "Autodromo Nazionale di Monza, Italy",
                "Circuit of The Americas, United States", "Shanghai International Circuit, China")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/boavista.png",
                "Circuito da Boavista, Portugal",
                Arrays.asList("Circuito da Boavista, Portugal", "Jeddah Corniche Circuit, Saudi Arabia",
                "Circuit of The Americas, United States", "Autodromo José Carlos Pace, Brazil")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/jerez.png",
                "Circuito de Jerez, Spain",
                Arrays.asList("Circuito de Jerez, Spain", "Circuit de Barcelona-Catalunya, Spain",
                "Fair Park Dallas, United States", "Marina Bay Street Circuit, Singapore")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/madring.png",
                "Circuito de Madring, Spain",
                Arrays.asList("Circuito de Madring, Spain", "Baku City Circuit, Azerbaijan",
                "Albert Park Circuit, Australia", "Suzuka International Racing Course, Japan")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/monsanto.png",
                "Circuito de Monsanto, Portugal",
                Arrays.asList("Circuito de Monsanto, Portugal", "Circuit Bremgarten, Switzerland",
                "Donington Park, United Kingdom", "Istanbul Park, Türkiye")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/jarama.png",
                "Circuito del Jarama, Spain",
                Arrays.asList("Circuito del Jarama, Spain", "Phoenix Street Circuit, United States",
                "Hungaroring, Hungary", "Circuit Zandvoort, Netherlands")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/detroit.png",
                "Detroit Street Circuit, United States",
                Arrays.asList("Detroit Street Circuit, United States", "Pescara Circuit, Italy",
                "Phoenix Street Circuit, United States", "Riverside International Raceway, United States")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/doningtonpark.png",
                "Donington Park, United Kingdom",
                Arrays.asList("Donington Park, United Kingdom", "Ain-Diab Circuit, Morocco",
                "Nurburgring, Germany", "Circuito De Jerez, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/princegeorge.png",
                "East London-Prince George, South Africa",
                Arrays.asList("East London-Prince George, South Africa", "Marina Bay Street Circuit, Singapore",
                "Nurburgring, Germany", "Autodromo Internazionale Enzo e Dino Ferrari, Italy")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/dallas.png",
                "Fair Park Dallas, United States",
                Arrays.asList("Fair Park Dallas, United States", "Bahrain International Circuit, Bahrain",
                "Miami International Autodrome, United States", "Circuit Bremgarten, Switzerland")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/fuji.png",
                "Fuji Speedway, Japan",
                Arrays.asList("Fuji Speedway, Japan", "Bahrain International Circuit, Bahrain",
                "Miami International Autodrome, United States", "Circuit Zolder, Belgium")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/hockenheimring.png",
                "Hockenheimring, Germany",
                Arrays.asList("Hockenheimring, Germany", "Suzuka International Racing Course, Japan",
                "Circuit Zolder, Belgium", "Autodromo Nazionale di Monza, Italy")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/hungaroring.png",
                "Hungaroring, Hungary",
                Arrays.asList("Hungaroring, Hungary", "Circuit Mont-Tremblant, Canada",
                "Phoenix Street Circuit, United States", "Circuito da Boavista, Portugal")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/indianapolis.png",
                "Indianapolis Motor Speedway, United States",
                Arrays.asList("Indianapolis Motor Speedway, United States", "Circuito da Boavista, Portugal",
                "Circuit Dijon-Prenois, France", "Circuit de Spa-Francorchamps, Belgium")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/istanbul.png",
                "Istanbul Park, Türkiye",
                Arrays.asList("Istanbul Park, Türkiye", "Hungaroring, Hungary",
                "Circuit de Nevers Magny-Cours, France", "Circuit de Barcelona-Catalunya, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/jeddah.png",
                "Jeddah Corniche Circuit, Saudi Arabia",
                Arrays.asList("Jeddah Corniche Circuit, Saudi Arabia", "Circuito de Jerez, Spain",
                "Caesars Palace, United States", "Circuit de Pedralbes, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/korea.png",
                "Korea International Circuit, South Korea",
                Arrays.asList("Korea International Circuit, South Korea", "Anderstorp, Sweden",
                "Autódromo do Estoril, Portugal", "Autódromo Internacional do Rio de Janeiro, Brazil")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/kyalami.png",
                "Kyalami, South Africa",
                Arrays.asList("Kyalami, South Africa", "Autodromo Internazionale del Mugello, Italy",
                "Nurburgring, Germany", "Bahrain International Circuit, Bahrain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/vegas.png",
                "Las Vegas Strip Circuit, United States",
                Arrays.asList("Las Vegas Strip Circuit, United States", "Caesars Palace, United States",
                "Circuit Dijon-Prenois, France", "Circuit de Charade, France")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/longbeach.png",
                "Long Beach, United States",
                Arrays.asList("Long Beach, United States", "Fuji Speedway, Japan",
                "Pescara Circuit, Italy", "Hockenheimring, Germany")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/qatar.png",
                "Lusail International Circuit, Qatar",
                Arrays.asList("Lusail International Circuit, Qatar", "Jeddah Corniche Circuit, Saudi Arabia",
                "Autodromo Nazionale di Monza, Italy", "Circuit Zandvoort, Netherlands")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/singapore.png",
                "Marina Bay Street Circuit, Singapore",
                Arrays.asList("Marina Bay Street Circuit, Singapore", "Zeltweg, Austria",
                "Sochi Autodrom, Russia", "Circuit de Reims-Gueux, France")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/miami.png",
                "Miami International Autodrome, United States",
                Arrays.asList("Miami International Autodrome, United States", "TI Circuit-Aida, Japan",
                "Sepang, Malaysia", "Fuji Speedway, Japan")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/montjuic.png",
                "Montjuïc Circuit, Spain",
                Arrays.asList("Montjuïc Circuit, Spain", "Silverstone Circuit, United Kingdom",
                "Autódromo Hermanos Rodríguez, Mexico", "Adelaide Street Circuit, Australia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/mosport.png",
                "Mosport Park, Canada",
                Arrays.asList("Mosport Park, Canada", "Red Bull Ring, Austria",
                "Istanbul Park, Türkiye", "Sepang, Malaysia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/nivelles-baulers.png",
                "Nivelles-Baulers, Belgium",
                Arrays.asList("Nivelles-Baulers, Belgium", "Sebring, United States",
                "Brands Hatch, United Kingdom", "Circuit de Monaco, Monaco")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/nurburgring.png",
                "Nurburgring, Germany",
                Arrays.asList("Nurburgring, Germany", "Zeltweg, Austria",
                "Sochi Autodrom, Russia", "TI Circuit-Aida, Japan")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/pescara.png",
                "Pescara Circuit, Italy",
                Arrays.asList("Pescara Circuit, Italy", "Korea international Circuit, South Korea",
                "Las Vegas Strip Circuit, United States", "Silverstone Circuit, United Kingdom")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/phoenix.png",
                "Phoenix Street Circuit, United States",
                Arrays.asList("Phoenix Street Circuit, United States", "Fair Park Dallas, United States",
                "Baku City Circuit, Azerbaijan", "Circuit Paul Ricard, France")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/austria.png",
                "Red Bull Ring, Austria",
                Arrays.asList("Red Bull Ring, Austria", "Korea International Circuit, South Korea",
                "Bugatti Au Mans, France", "Circuito de Monsanto, Portugal")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/riverside.png",
                "Riverside International Raceway, United States",
                Arrays.asList("Riverside International Raceway, United States", "Long Beach, United States",
                "Autodromo Internazionale Enzo e Dino Ferrari, Italy", "Circuit de Charade, France")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/roven-les-essarts.png",
                "Roven-Les-Essarts, France",
                Arrays.asList("Roven-Les-Essarts, France", "Autodromo Oscar y Juan Galvez, Argentina",
                "Circuit de Reims-Gueux, France", "Circuit de Spa-Francorchamps, Belgium")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/sebring.png",
                "Sebring, United States",
                Arrays.asList("Sebring, United States", "Lusail International Circuit, Qatar",
                "Nivelles-Baulers, Belgium", "Anderstorp, Sweden")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/sepang.png",
                "Sepang, Malaysia",
                Arrays.asList("Sepang, Malaysia", "Circuit Zandvoort, Netherlands",
                "Fuji Speedway, Japan", "Istanbul Park, Türkiye")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/china.png",
                "Shanghai International Circuit, China",
                Arrays.asList("Shanghai International Circuit, China", "Marina Bay Street Circuit, Singapore",
                "Red Bull Ring, Austria", "Brands Hatch, United Kingdom")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/silverstone.png",
                "Silverstone Circuit, United Kingdom",
                Arrays.asList("Silverstone Circuit, United Kingdom", "Fair Park Dallas, United States",
                "Baku City Circuit, Azerbaijan", "Circuito de Madring, Spain")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/sochi.png",
                "Sochi Autodrom, Russia",
                Arrays.asList("Sochi Autodrom, Russia", "Yas Marina Circuit, United Arab Emirates",
                "Sepang, Malaysia", "Autódromo Hermanos Rodríguez, Mexico")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/suzuka.png",
                "Suzuka international Racing Course, Japan",
                Arrays.asList("Suzuka international Racing Course, Japan", "Long Beach, United States",
                "Circuito del Jarama, Spain", "Sochi Autodrom, Russia")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/aida.png",
                "TI Circuit-Aida, Japan",
                Arrays.asList("TI Circuit-Aida, Japan", "Mosport Park, Canada",
                "Adelaide Street Circuit, Australia", "Circuit de Monaco, Monaco")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/valencia.png",
                "Valencia Street Circuit, Spain",
                Arrays.asList("Valencia Street Circuit, Spain", "Las Vegas Strip Circuit, United States",
                "Lusail International Circuit, Qatar", "Shanghai International Circuit, China")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/watkins.png",
                "Watkins Glen, United States",
                Arrays.asList("Watkins Glen, United States", "Silverstone Circuit, United Kingdom",
                "Indianapolis Motor Speedway, United States", "Brands Hatch, United Kingdom")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/uae.png",
                "Yas Marina Circuit, United Arab Emirates",
                Arrays.asList("Yas Marina Circuit, United Arab Emirates", "Sebring, United States",
                "Circuit Paul Ricard, France", "Circuit Gilles-Villeneuve, Canada")
        ));

        questions.add(new question(
                "/Users/danimaves/Desktop/tracks/zeltweg.png",
                "Zeltweg, Austria",
                Arrays.asList("Zeltweg, Austria", "Montjuïc Circuit, Spain",
                "Circuit de Spa-Francorchamps, Belgium", "TI Circuit-Aida, Japan")
        ));

    }

    private void showCurrentQuestion() {
        //if statement to determine if you win or lose
        if (lives <= 0) {
            endGame("You ran out of lives!");
            return;
        }
        if (currentQuestionIndex >= questions.size()) {
            endGame("You knew all the tracks! Good job!");
            return;
        }

        //format on how the question is asked
        question trackQuestions = questions.get(currentQuestionIndex);
        questionLabel.setText((currentQuestionIndex + 1) + ": Which track is this?");

        //adds image into the image view
        File file = new File(trackQuestions.getImageFile());
        Image trackImage = new Image(file.toURI().toString(), true);
        imageView.setImage(trackImage);

        //randomizes questions
        List<String> shuffledOptions = new ArrayList<>(trackQuestions.getOptions());
        Collections.shuffle(shuffledOptions);

        //creates a button for each multiple choice option for the question and shuffles
        optionsBox.getChildren().clear();
        for (String option : shuffledOptions) {
            Button button = new Button(option);
            button.setMaxWidth(Double.MAX_VALUE);
            button.setFont(Font.font("DIN Condensed", 18));
            button.setStyle("-fx-padding: 10; -fx-background-color: white; -fx-border-color: teal; -fx-border-radius: 5;");
            button.setOnAction(e -> handleAnswer(option, trackQuestions.getCorrectAnswer()));
            optionsBox.getChildren().add(button);
        }
    }

    private void handleAnswer(String selected, String correct) {
        //if statement for each button clicked, seeing if answer is right or wrong
        if (selected.equals(correct)) {
            score++;
            tryAgain.setVisible(false);
            updateHUD();
            currentQuestionIndex++;
            showCurrentQuestion();
        } else {
            lives--;
            tryAgain.setVisible(true);
            tryAgain.setText("Try Again");
            updateHUD();
            showCurrentQuestion();
        }
    }

    private void updateHUD() {
        //updates score and lives after each button clicked
        scoreLabel.setText("Score: " + score);
        livesLabel.setText("Lives: " + lives);
    }

    private void endGame(String message) {
        //when game is over, sets the properties to show user how they did
        imageView.setVisible(false);
        optionsBox.setVisible(false);
        tryAgain.setVisible(false);
        questionLabel.setText(message);
        questionLabel.setVisible(true);
        restartButton.setVisible(true);
    }

}
