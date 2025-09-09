# Weather-Report

App del clima en Java conectada a una API que registra el clima, temperatura, velocidad del viento, humedad.
Herramientas utilizadas:
- Java
- InteliJ
- La clase JFrame para el GUI
- API: Geocoding API

## Observacion
En mi clase WeatherAppGUI para cargar las imagenes utilice dos metodos uno para escalar las imagenes dentro de los botones 
y otra para escalar las demas imagenes:
```java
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
```

# ScreenShoot
![](src/screen/MenuInicio.jpg)
![](src/screen/searching1.jpg)
![](src/screen/searching2.jpg)
![](src/screen/searching3.jpg)