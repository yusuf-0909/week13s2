package org.example;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import java.io.*;
import java.util.ArrayList;
import javafx.util.Duration;

public class Main extends Application {
    //problem 2
    ArrayList<String[]> cards = new ArrayList<>();
    int index = 0;
    boolean questionShow = true;

    //problem 3
    int secondsLeft = 0;
    Timeline timeline;

    //problem 4
    Stage stage1;
    ListView<String> list = new ListView<>();

    @Override
    public void start(Stage stage) {

        //problem 1
//        TextField category = new TextField();
//        TextField amount = new TextField();
//        TextField note = new TextField();
//        Label status = new Label();
//        TextArea summary = new TextArea();
//        summary.setEditable(false);
//
//        Button addBtn = new Button("Add expense");
//        Button showBtn = new Button("Show summary");
//        Button clearBtn = new Button("Clear fields");
//
//        addBtn.setOnAction(e -> {
//            try {
//                String c = category.getText().trim();
//                String a = amount.getText().trim();
//                String n = note.getText().trim();
//
//                if (c.isEmpty() || a.isEmpty()) {
//                    throw new Exception();
//                }
//                double val = Double.parseDouble(a);
//
//                BufferedWriter bw = new BufferedWriter(new FileWriter("expenses.txt", true));
//                bw.write(c + "|" + val + "|" + n);
//                bw.newLine();
//                bw.close();
//
//                status.setStyle("-fx-text-fill: green;");
//                status.setText("Saved");
//            } catch (Exception ex) {
//                status.setStyle("-fx-text-fill: red;");
//                status.setText("Error");
//            }
//        });
//        showBtn.setOnAction(e -> {
//            try {
//                BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
//                String line;
//                double total = 0;
//                summary.clear();
//
//                while ((line = br.readLine()) != null) {
//                    String[] p = line.split("\\|");
//                    String c = p[0];
//                    double a = Double.parseDouble(p[1]);
//                    String n = p.length > 2 ? p[2] : "";
//                    total += a;
//                    summary.appendText(c + " --- $" + String.format("%.2f", a) + " (" + n + ")\n");
//                }
//                summary.appendText("Total: $" + String.format("%.2f", total));
//                br.close();
//            } catch (Exception ex) {
//                summary.setText("File reading error");
//            }
//        });
//        clearBtn.setOnAction(e -> {
//            category.clear();
//            amount.clear();
//            note.clear();
//            status.setText("");
//        });
//
//        GridPane form = new GridPane();
//        form.setHgap(10);
//        form.setVgap(12);
//        form.add(new Label("Category:"), 0, 0);
//        form.add(category, 1, 0);
//        form.add(new Label("Amount:"), 0, 1);
//        form.add(amount, 1, 1);
//        form.add(new Label("Note:"), 0, 2);
//        form.add(note, 1, 2);
//
//        VBox root = new VBox(12, form, addBtn, showBtn, clearBtn, status, summary);
//        root.setStyle("-fx-padding: 20;");
//        root.setAlignment(Pos.CENTER);
//
//        Scene scene = new Scene(root, 460, 420);
//        stage.setTitle("Expense tracker");
//        stage.setScene(scene);
//        stage.show();

        //problem 2
//        try {
//            BufferedReader br = new BufferedReader(new FileReader("cards.txt"));
//            String line;
//            while ((line = br.readLine()) != null) {
//                cards.add(line.split("\\|"));
//            }
//            br.close();
//        } catch (Exception e) {}
//        if (cards.isEmpty()) {
//            Label msg = new Label("No cards found. Add cards to cards.txt and restart.");
//            Scene scene = new Scene(new VBox(msg), 400, 200);
//            stage.setScene(scene);
//            stage.show();
//            return;
//        }
//        Label counter = new Label();
//        Label card = new Label();
//        card.setWrapText(true);
//        Button flip = new Button("Flip");
//        Button next = new Button("Next");
//        Button prev = new Button("Previous");
//
//        Runnable update = () -> {
//            counter.setText("Card " + (index + 1) + " / " + cards.size());
//            if (questionShow) {
//                card.setText(cards.get(index)[0]);
//                card.setStyle("-fx-background-color: lightblue;");
//            } else {
//                card.setText(cards.get(index)[1]);
//                card.setStyle("-fx-background-color: lightgreen;");
//            }
//        };
//        flip.setOnAction(e -> {
//            questionShow = !questionShow;
//            update.run();
//        });
//        next.setOnAction(e -> {
//            index = (index + 1) % cards.size();
//            questionShow = true;
//            update.run();
//        });
//        prev.setOnAction(e -> {
//            index = (index - 1 + cards.size()) % cards.size();
//            questionShow = true;
//            update.run();
//        });
//
//        update.run();
//
//        VBox root = new VBox(16, counter, card, flip, next, prev);
//        root.setAlignment(Pos.CENTER);
//        root.setStyle("-fx-padding: 30;");
//        Scene scene = new Scene(root, 480, 300);
//        stage.setTitle("Flashcards");
//        stage.setScene(scene);
//        stage.show();

        //problem 3
//        TextField input = new TextField();
//        Label time = new Label("00:00");
//        time.setFont(Font.font("Monospaced", FontWeight.BOLD, 52));
//        Label error = new Label();
//        Button start = new Button("Start");
//        Button pause = new Button("Pause/Resume");
//        Button reset = new Button("Reset");
//        FadeTransition ft = new FadeTransition(Duration.seconds(0.5), time);
//
//        KeyFrame kf = new KeyFrame(Duration.millis(1000), e -> {
//            secondsLeft--;
//            int min = secondsLeft / 60;
//            int sec = secondsLeft % 60;
//            time.setText(String.format("%02d:%02d", min, sec));
//
//            if (secondsLeft <= 0) {
//                timeline.stop();
//                ft.setFromValue(1.0);
//                ft.setToValue(0.1);
//                ft.setCycleCount(Animation.INDEFINITE);
//                ft.setAutoReverse(true);
//                ft.play();
//                time.setStyle("-fx-text-fill: red;");
//            }
//        });
//
//        timeline = new Timeline(kf);
//        timeline.setCycleCount(Animation.INDEFINITE);
//
//        start.setOnAction(e -> {
//            try {
//                int minutes = Integer.parseInt(input.getText().trim());
//                if (minutes <= 0) throw new Exception();
//                secondsLeft = minutes * 60;
//                error.setText("");
//                timeline.playFromStart();
//            } catch (Exception ex) {
//                error.setText("Invalid input, enter a positive integer");
//            }
//        });
//        pause.setOnAction(e -> {
//            if (timeline.getStatus() == Animation.Status.RUNNING) {
//                timeline.pause();
//            } else {
//                timeline.play();
//            }
//        });
//        reset.setOnAction(e -> {
//            timeline.stop();
//            secondsLeft = 0;
//            time.setText("00:00");
//            time.setStyle("");
//            ft.stop();
//        });
//
//        VBox root = new VBox(16, input, time, start, pause, reset, error);
//        root.setAlignment(Pos.CENTER);
//        root.setStyle("-fx-padding: 30;");
//        Scene scene = new Scene(root, 340, 260);
//        stage.setTitle("Countdown Timer");
//        stage.setScene(scene);
//        stage.show();

        //problem 4
        stage1 = stage;
        showListScene();
    }
    void loadContacts() {
        list.getItems().clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                list.getItems().add(p[0] + " --- " + p[1] + " @ " + p[2]);
            }
            br.close();
        } catch (Exception e) {}
    }
    void showListScene() {
        loadContacts();
        Button add = new Button("Add new");
        Button delete = new Button("Delete selected");
        Button refresh = new Button("Refresh");

        add.setOnAction(e -> showAddScene());
        delete.setOnAction(e -> {
            String selected = list.getSelectionModel().getSelectedItem();
            if (selected == null) return;

            ArrayList<String> lines = new ArrayList<>();
            try {
                BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
                String line;
                while ((line = br.readLine()) != null) {
                    if (!selected.contains(line.split("\\|")[0])) {
                        lines.add(line);
                    }
                }
                br.close();

                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt"));
                for (String l : lines) {
                    bw.write(l);
                    bw.newLine();
                }
                bw.close();
            } catch (Exception ex) {}

            loadContacts();
        });
        refresh.setOnAction(e -> loadContacts());

        VBox root = new VBox(10, list, add, delete, refresh);
        root.setStyle("-fx-padding: 20;");
        stage1.setScene(new Scene(root, 480, 380));
        stage1.setTitle("Contacts");
        stage1.show();
    }
    void showAddScene() {
        TextField name = new TextField();
        TextField phone = new TextField();
        TextField email = new TextField();
        Label error = new Label();
        Button save = new Button("Save");
        Button cancel = new Button("Cancel");

        save.setOnAction(e -> {
            try {
                if (name.getText().isEmpty() || phone.getText().isEmpty() || email.getText().isEmpty())
                    throw new Exception();
                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt", true));
                bw.write(name.getText() + "|" + phone.getText() + "|" + email.getText());
                bw.newLine();
                bw.close();
                showListScene();
            } catch (Exception ex) {
                error.setText("Error saving");
            }
        });
        cancel.setOnAction(e -> showListScene());
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Name:"), 0, 0);
        grid.add(name, 1, 0);
        grid.add(new Label("Phone:"), 0, 1);
        grid.add(phone, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(email, 1, 2);
        VBox root = new VBox(10, grid, save, cancel, error);
        root.setStyle("-fx-padding: 20;");

        stage1.setScene(new Scene(root, 480, 380));
        stage1.show();
    }

    public static void main(String[] args) {
        launch();
    }
}