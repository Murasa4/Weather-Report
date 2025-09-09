import org.json.simple.JSONObject;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class WeatherAppGui extends JFrame {

    private JSONObject weatherData;

    public WeatherAppGui() {
        super("Weather Report");

        setDefaultCloseOperation(EXIT_ON_CLOSE );


        setSize(500, 700);

        setLocationRelativeTo(null);

        setLayout(null);

        setResizable(false);

        addGuiComponents();

    }

    private void addGuiComponents() {


        // img weather
        JLabel weatherConditionImage = new JLabel(getScaledImage("src/img-weather/cloudy.png", 200,200));
        weatherConditionImage.setBounds(0, 125, 450, 217);
        add(weatherConditionImage);


        //temperatura
        JLabel temperatureText = new JLabel("-- C");
        temperatureText.setBounds(0,350,450,54);
        temperatureText.setFont(new Font("Dialog", Font.BOLD, 48));

        temperatureText.setHorizontalAlignment(SwingConstants.CENTER);
        add(temperatureText);

        // condicion
        JLabel weatherConditionDescription = new JLabel("Despejado");
        weatherConditionDescription.setBounds(0, 405, 450, 36);
        weatherConditionDescription.setFont(new Font("Dialog", Font.PLAIN, 32));
        weatherConditionDescription.setHorizontalAlignment(SwingConstants.CENTER);
        add(weatherConditionDescription);

        //humedad
        JLabel humidityImage = new JLabel(getScaledImage("src/img-weather/humidity.png", 70, 70));
        humidityImage.setBounds(15,500,74,66);
        add(humidityImage);

        //humedad texto
        JLabel humidityText = new JLabel("<html> <b>Humedad</b> <br> --% </html>");
        humidityText.setBounds(90,500,150,55);
        humidityText.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(humidityText);

        // windspeed
        JLabel windSpeedImage = new JLabel(getScaledImage("src/img-weather/windspeed.png", 70,70));
        windSpeedImage.setBounds(220,500,74,66);
        add(windSpeedImage);

        // windspeed text
        JLabel windSpeedText = new JLabel("<html> <b>Velocidad del Viento</b> <br> --Km/h </html>");
        windSpeedText.setBounds(310,500,150,55);
        windSpeedText.setFont(new Font("Dialog", Font.PLAIN, 16));
        add(windSpeedText);

        // search
        JTextField searchTextField = new JTextField();
        searchTextField.setBounds(15, 15, 351, 45);
        searchTextField.setFont(new Font("Dialog", Font.PLAIN, 24));
        add(searchTextField);

        JButton searchButton = new JButton();
        searchButton.setBounds(375, 13, 47, 45);
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userInput = searchTextField.getText();

                if(userInput.replaceAll("\\s", "").length() <= 0) {
                    return;
                }

                weatherData = WeatherApp.getWeatherData(userInput);

                if (weatherData == null) {
                    JOptionPane.showMessageDialog(null, "No se pudo obtener el clima para: " + userInput);
                    return;
                }


                String weatherCondition = (String) weatherData.get("weather_condition");

                switch (weatherCondition) {
                    case "Despejado":
                        weatherConditionImage.setIcon(getScaledImage("src/img-weather/clear.png", 200,200));
                        break;
                    case "Nublado":
                        weatherConditionImage.setIcon(getScaledImage("src/img-weather/cloudy.png", 200,200));
                        break;
                    case "Lluvia":
                        weatherConditionImage.setIcon(getScaledImage("src/img-weather/rain.png", 200,200));
                        break;
                    case "Nieve":
                        weatherConditionImage.setIcon(getScaledImage("src/img-weather/snow.png", 200,200));
                        break;
                }


                double temperature = (double) weatherData.get("temperature");
                temperatureText.setText(temperature + " C");


                weatherConditionDescription.setText(weatherCondition);

                long humidity = (long) weatherData.get("humidity");
                humidityText.setText("<html><b>Humedad</b> <br>" + humidity + "%</html>");

                double windspeed = (double) weatherData.get("windspeed");
                windSpeedText.setText("<html><b>Velocidad del Viento</b> <br>" + windspeed + "km/h</html>");
            }
        });
        add(searchButton);


        setButtonImage(searchButton, "src/img-weather/search.png");

        add(searchButton);

    }

    //escalar imagenes
    private ImageIcon getScaledImage(String resourcePath, int width, int height) {
        try {
            BufferedImage image = ImageIO.read(new File(resourcePath));
            Image scaled = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (IOException ex) {
            ex.printStackTrace();
            System.out.println("Sin Resultados");
            return null;
        }
    }
    // escalar botones
    private void setButtonImage(JButton button, String resourcePath) {
        try {
            BufferedImage image = ImageIO.read(new File(resourcePath));
            Image scaled = image.getScaledInstance(button.getWidth(), button.getHeight(), Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaled));
        } catch (IOException ex) {
            ex.printStackTrace();
            System.out.println("Sin Resultados");
        }
    }
}
