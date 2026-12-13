import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.RoundRectangle2D;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GoRide {

    static final Color NAVY = new Color(0x14, 0x2B, 0x4A);
    static final Color NAVY_LIGHT = new Color(0x1E, 0x3D, 0x68);
    static final Color ORANGE = new Color(0xFF, 0x8A, 0x00);
    static final Color ORANGE_HOVER = new Color(0xE6, 0x7A, 0x00);
    static final Color BG_LIGHT = new Color(0xF5, 0xF7, 0xFA);
    static final Color CARD_WHITE = Color.WHITE;
    static final Color TEXT_DARK = new Color(0x2B, 0x34, 0x40);
    static final Color TEXT_MUTED = new Color(0x64, 0x74, 0x8B);
    static final Color BORDER_SOFT = new Color(0xE2, 0xE8, 0xF0);
    static final Color SUCCESS_GREEN = new Color(0x16, 0xA3, 0x4A);
    static final Color DANGER_RED = new Color(0xDC, 0x26, 0x26);
    static final Color PENDING_AMBER = new Color(0xD9, 0x77, 0x06);

    static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 24);
    static final Font FONT_HEADING = new Font("SansSerif", Font.BOLD, 18);
    static final Font FONT_SUBHEAD = new Font("SansSerif", Font.BOLD, 14);
    static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 13);
    static final Font FONT_BODY_BOLD = new Font("SansSerif", Font.BOLD, 13);
    static final Font FONT_SMALL = new Font("SansSerif", Font.PLAIN, 12);
    static final Font FONT_STAT = new Font("SansSerif", Font.BOLD, 26);

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            GoRideAppFrame frame = new GoRideAppFrame();
            frame.setVisible(true);
        });
    }
}

abstract class Vehicle {
    private final String type;
    private final String description;
    private final double baseFare;
    private final double ratePerKm;
    private final int passengerCapacity;
    private final String imageUrl;

    public Vehicle(String type, String description, double baseFare, double ratePerKm, int passengerCapacity, String imageUrl) {
        this.type = type;
        this.description = description;
        this.baseFare = baseFare;
        this.ratePerKm = ratePerKm;
        this.passengerCapacity = passengerCapacity;
        this.imageUrl = imageUrl;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public abstract double calculateFare(double distanceKm);

    public String getFareFormulaText() {
        return String.format(Locale.US, "Rs. %.0f + Rs. %.0f / KM", baseFare, ratePerKm);
    }

    @Override
    public String toString() {
        return type + " (" + getFareFormulaText() + ")";
    }
}

class TukTuk extends Vehicle {
    public TukTuk() {
        super(
                "Tuk-Tuk",
                "Quick city three-wheeler for short trips & traffic beats",
                100.0,
                70.0,
                3,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/4/41/Auto_rickshaw_in_Sri_Lanka.jpg/640px-Auto_rickshaw_in_Sri_Lanka.jpg"
        );
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm <= 0) {
            return getBaseFare();
        }
        return getBaseFare() + (getRatePerKm() * distanceKm);
    }
}

class Bike extends Vehicle {
    public Bike() {
        super(
                "Bike",
                "Fast solo commuter ride with lowest per-KM cost",
                100.0,
                50.0,
                1,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Motorcycle_commuter.jpg/640px-Motorcycle_commuter.jpg"
        );
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm <= 0) {
            return getBaseFare();
        }
        return getBaseFare() + (getRatePerKm() * distanceKm);
    }
}

class Car extends Vehicle {
    public Car() {
        super(
                "Car",
                "Air-conditioned comfort sedan for everyday travel",
                200.0,
                100.0,
                4,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/Modern_sedan_car.jpg/640px-Modern_sedan_car.jpg"
        );
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm <= 0) {
            return getBaseFare();
        }
        return getBaseFare() + (getRatePerKm() * distanceKm);
    }
}

class Van extends Vehicle {
    public Van() {
        super(
                "Van",
                "Spacious group & airport ride with extra luggage room",
                300.0,
                130.0,
                8,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9b/Passenger_van.jpg/640px-Passenger_van.jpg"
        );
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm <= 0) {
            return getBaseFare();
        }
        return getBaseFare() + (getRatePerKm() * distanceKm);
    }
}

class Customer {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String username;
    private String password;

    public Customer(String fullName, String email, String phoneNumber, String username, String password) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.username = username;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

class Booking {
    private final String bookingId;
    private final String customerUsername;
    private final String customerName;
    private final String vehicleType;
    private final String pickup;
    private final String destination;
    private final double distanceKm;
    private final double fare;
    private String status;

    public Booking(String bookingId, String customerUsername, String customerName, String vehicleType,
                   String pickup, String destination, double distanceKm, double fare, String status) {
        this.bookingId = bookingId;
        this.customerUsername = customerUsername;
        this.customerName = customerName;
        this.vehicleType = vehicleType;
        this.pickup = pickup;
        this.destination = destination;
        this.distanceKm = distanceKm;
        this.fare = fare;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getPickup() {
        return pickup;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public double getFare() {
        return fare;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

class BookingManager {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private int bookingSequence = 1001;

    public BookingManager() {
        vehicles.add(new TukTuk());
        vehicles.add(new Bike());
        vehicles.add(new Car());
        vehicles.add(new Van());

        Customer sample1 = new Customer("Nimal Perera", "nimal@example.com", "0771234567", "nimal", "pass123");
        Customer sample2 = new Customer("Kasun Silva", "kasun@example.com", "0719876543", "kasun", "pass123");
        customers.add(sample1);
        customers.add(sample2);

        Vehicle car = getVehicleByType("Car");
        Vehicle tuktuk = getVehicleByType("Tuk-Tuk");
        Vehicle van = getVehicleByType("Van");

        bookings.add(new Booking(
                generateNextBookingId(),
                sample1.getUsername(),
                sample1.getFullName(),
                "Car",
                "Colombo Fort",
                "Dehiwala",
                11.5,
                car.calculateFare(11.5),
                "Confirmed"
        ));
        bookings.add(new Booking(
                generateNextBookingId(),
                sample1.getUsername(),
                sample1.getFullName(),
                "Tuk-Tuk",
                "Nugegoda",
                "Maharagama",
                4.2,
                tuktuk.calculateFare(4.2),
                "Pending"
        ));
        bookings.add(new Booking(
                generateNextBookingId(),
                sample2.getUsername(),
                sample2.getFullName(),
                "Van",
                "Kandy Town",
                "Peradeniya",
                6.0,
                van.calculateFare(6.0),
                "Pending"
        ));
    }

    private synchronized String generateNextBookingId() {
        return "GR-" + (bookingSequence++);
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public Vehicle getVehicleByType(String type) {
        for (Vehicle v : vehicles) {
            if (v.getType().equalsIgnoreCase(type)) {
                return v;
            }
        }
        return vehicles.get(0);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> getBookingsForCustomer(String username) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings) {
            if (b.getCustomerUsername().equalsIgnoreCase(username)) {
                result.add(b);
            }
        }
        return result;
    }

    public boolean isAdminCredentials(String usernameOrEmail, String password) {
        return ADMIN_USERNAME.equals(usernameOrEmail.trim()) && ADMIN_PASSWORD.equals(password);
    }

    public Customer authenticateCustomer(String usernameOrEmail, String password) {
        String key = usernameOrEmail.trim().toLowerCase(Locale.ROOT);
        for (Customer c : customers) {
            boolean matchesUser = c.getUsername().toLowerCase(Locale.ROOT).equals(key)
                    || c.getEmail().toLowerCase(Locale.ROOT).equals(key);
            if (matchesUser && c.getPassword().equals(password)) {
                return c;
            }
        }
        return null;
    }

    public boolean isUsernameOrEmailTaken(String username, String email) {
        String u = username.trim().toLowerCase(Locale.ROOT);
        String e = email.trim().toLowerCase(Locale.ROOT);
        for (Customer c : customers) {
            if (c.getUsername().toLowerCase(Locale.ROOT).equals(u)
                    || c.getEmail().toLowerCase(Locale.ROOT).equals(e)) {
                return true;
            }
        }
        return false;
    }

    public Customer registerCustomer(String fullName, String email, String phoneNumber, String username, String password) {
        Customer c = new Customer(fullName.trim(), email.trim(), phoneNumber.trim(), username.trim(), password);
        customers.add(c);
        return c;
    }

    public double calculateEstimatedFare(String vehicleType, double distanceKm) {
        Vehicle v = getVehicleByType(vehicleType);
        return v.calculateFare(distanceKm);
    }

    public Booking createBooking(Customer customer, String vehicleType, String pickup, String destination, double distanceKm) {
        Vehicle v = getVehicleByType(vehicleType);
        double fare = v.calculateFare(distanceKm);
        String id = generateNextBookingId();
        Booking booking = new Booking(
                id,
                customer.getUsername(),
                customer.getFullName(),
                v.getType(),
                pickup.trim(),
                destination.trim(),
                distanceKm,
                fare,
                "Pending"
        );
        bookings.add(0, booking);
        return booking;
    }

    public boolean cancelBookingByCustomer(String bookingId, String customerUsername) {
        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId) && b.getCustomerUsername().equalsIgnoreCase(customerUsername)) {
                if ("Pending".equalsIgnoreCase(b.getStatus())) {
                    b.setStatus("Cancelled");
                    return true;
                }
            }
        }
        return false;
    }

    public boolean updateBookingStatusByAdmin(String bookingId, String newStatus) {
        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                b.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }
}

class RoundedPanel extends JPanel {
    private final int cornerRadius;
    private final Color fillColor;
    private final Color borderColor;

    public RoundedPanel(int cornerRadius, Color fillColor, Color borderColor) {
        this.cornerRadius = cornerRadius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        RoundRectangle2D shape = new RoundRectangle2D.Float(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);

        if (fillColor != null) {
            g2.setColor(fillColor);
            g2.fill(shape);
        }
        if (borderColor != null) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.2f));
            g2.draw(shape);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}

class RoundedButton extends JButton {
    private final int cornerRadius;
    private Color normalBg;
    private Color hoverBg;
    private Color fgColor;
    private Color borderColor;

    public RoundedButton(String text, Color bg, Color hoverBg, Color fg, Color borderColor, int radius) {
        super(text);
        this.normalBg = bg;
        this.hoverBg = hoverBg;
        this.fgColor = fg;
        this.borderColor = borderColor;
        this.cornerRadius = radius;
        setFont(GoRide.FONT_BODY_BOLD);
        setForeground(fgColor);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setMargin(new Insets(10, 18, 10, 18));
    }

    public static RoundedButton primaryOrange(String text) {
        return new RoundedButton(text, GoRide.ORANGE, GoRide.ORANGE_HOVER, Color.WHITE, null, 10);
    }

    public static RoundedButton primaryNavy(String text) {
        return new RoundedButton(text, GoRide.NAVY, GoRide.NAVY_LIGHT, Color.WHITE, null, 10);
    }

    public static RoundedButton outlineButton(String text) {
        return new RoundedButton(text, Color.WHITE, GoRide.BG_LIGHT, GoRide.NAVY, GoRide.BORDER_SOFT, 10);
    }

    public static RoundedButton dangerButton(String text) {
        return new RoundedButton(text, GoRide.DANGER_RED, new Color(0xB9, 0x1C, 0x1C), Color.WHITE, null, 10);
    }

    public static RoundedButton successButton(String text) {
        return new RoundedButton(text, GoRide.SUCCESS_GREEN, new Color(0x15, 0x80, 0x3D), Color.WHITE, null, 10);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        ButtonModel model = getModel();
        Color activeBg = model.isRollover() ? hoverBg : normalBg;

        RoundRectangle2D shape = new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, cornerRadius, cornerRadius);
        g2.setColor(activeBg);
        g2.fill(shape);

        if (borderColor != null) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.2f));
            g2.draw(shape);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}

class BrandArtwork {

    static JPanel createBrandLogoPanel(boolean darkTheme) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panel.setOpaque(false);

        JPanel badge = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(GoRide.ORANGE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));

                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.draw(new RoundRectangle2D.Float(8, 13, 24, 11, 6, 6));
                g2.drawLine(11, 13, 14, 9);
                g2.drawLine(14, 9, 26, 9);
                g2.drawLine(26, 9, 29, 13);
                g2.fillOval(11, 22, 6, 6);
                g2.fillOval(23, 22, 6, 6);
                g2.dispose();
            }
        };
        badge.setPreferredSize(new Dimension(40, 38));
        badge.setOpaque(false);

        JLabel title = new JLabel("GoRide");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(darkTheme ? Color.WHITE : GoRide.NAVY);

        JLabel tag = new JLabel("RIDE");
        tag.setFont(new Font("SansSerif", Font.BOLD, 10));
        tag.setForeground(GoRide.ORANGE);

        panel.add(badge);
        panel.add(title);
        panel.add(tag);
        return panel;
    }

    static JPanel createHeroIllustrationPanel(String imageUrl) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);

        Image loadedImage = null;
        if (imageUrl != null && !imageUrl.isEmpty()) {
            try {
                ImageIcon icon = new ImageIcon(URI.create(imageUrl).toURL());
                if (icon.getIconWidth() > 0 && icon.getIconHeight() > 0) {
                    loadedImage = icon.getImage().getScaledInstance(340, 180, Image.SCALE_SMOOTH);
                }
            } catch (Exception ignored) {
                loadedImage = null;
            }
        }

        final Image finalImage = loadedImage;
        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                g2.setColor(new Color(0x1E, 0x3D, 0x68));
                g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 18, 18));

                if (finalImage != null) {
                    int ix = (w - finalImage.getWidth(this)) / 2;
                    int iy = (h - finalImage.getHeight(this)) / 2;
                    g2.drawImage(finalImage, Math.max(8, ix), Math.max(8, iy), this);
                } else {
                    drawFallbackFleetIllustration(g2, w, h);
                }
                g2.dispose();
            }

            private void drawFallbackFleetIllustration(Graphics2D g2, int w, int h) {
                g2.setColor(new Color(0x28, 0x4E, 0x82));
                g2.fillRoundRect(20, h - 46, w - 40, 10, 6, 6);

                g2.setColor(GoRide.ORANGE);
                g2.fill(new RoundRectangle2D.Float(52, h - 98, w - 104, 42, 16, 16));
                g2.fill(new RoundRectangle2D.Float(92, h - 130, w - 184, 38, 14, 14));

                g2.setColor(new Color(0xE0, 0xF2, 0xFE));
                g2.fillRoundRect(102, h - 122, 68, 22, 6, 6);
                g2.fillRoundRect(180, h - 122, 68, 22, 6, 6);

                g2.setColor(Color.WHITE);
                g2.fillOval(76, h - 68, 34, 34);
                g2.fillOval(w - 110, h - 68, 34, 34);

                g2.setColor(GoRide.NAVY);
                g2.fillOval(84, h - 60, 18, 18);
                g2.fillOval(w - 102, h - 60, 18, 18);

                g2.setColor(new Color(0xFE, 0xF0, 0x8A));
                g2.fillOval(w - 64, h - 82, 12, 10);

                g2.setColor(new Color(0xCB, 0xD5, 0xE1));
                g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                g2.drawString("Instant Tuk-Tuk • Bike • Car • Van Dispatch", 28, 28);
            }
        };
        canvas.setPreferredSize(new Dimension(350, 190));
        canvas.setOpaque(false);
        wrapper.add(canvas, BorderLayout.CENTER);
        return wrapper;
    }

    static JPanel createVehicleGraphicPanel(Vehicle vehicle, int width, int height) {
        Image scaledRemote = null;
        if (vehicle.getImageUrl() != null && !vehicle.getImageUrl().isEmpty()) {
            try {
                ImageIcon icon = new ImageIcon(URI.create(vehicle.getImageUrl()).toURL());
                if (icon.getIconWidth() > 0 && icon.getIconHeight() > 0) {
                    scaledRemote = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                }
            } catch (Exception ignored) {
                scaledRemote = null;
            }
        }

        final Image img = scaledRemote;
        final String vType = vehicle.getType();

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();
                g2.setColor(new Color(0xEE, 0xF3, 0xF9));
                g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 12, 12));

                if (img != null) {
                    int x = (w - img.getWidth(this)) / 2;
                    int y = (h - img.getHeight(this)) / 2;
                    g2.drawImage(img, Math.max(0, x), Math.max(0, y), this);
                } else {
                    drawVehicleVector(g2, vType, w, h);
                }
                g2.dispose();
            }

            private void drawVehicleVector(Graphics2D g2, String type, int w, int h) {
                int baseY = h - 22;
                g2.setColor(new Color(0xCB, 0xD5, 0xE1));
                g2.drawLine(14, baseY, w - 14, baseY);

                g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                if ("Tuk-Tuk".equalsIgnoreCase(type)) {
                    g2.setColor(GoRide.ORANGE);
                    g2.fillRoundRect(w / 2 - 28, baseY - 34, 42, 24, 8, 8);
                    g2.setColor(GoRide.NAVY);
                    g2.drawRoundRect(w / 2 - 28, baseY - 34, 42, 24, 8, 8);
                    g2.fillOval(w / 2 - 22, baseY - 12, 12, 12);
                    g2.fillOval(w / 2 + 2, baseY - 12, 12, 12);
                } else if ("Bike".equalsIgnoreCase(type)) {
                    g2.setColor(GoRide.NAVY);
                    g2.drawOval(w / 2 - 28, baseY - 14, 14, 14);
                    g2.drawOval(w / 2 + 12, baseY - 14, 14, 14);
                    g2.setColor(GoRide.ORANGE);
                    g2.drawLine(w / 2 - 21, baseY - 7, w / 2 - 4, baseY - 22);
                    g2.drawLine(w / 2 - 4, baseY - 22, w / 2 + 19, baseY - 7);
                    g2.drawLine(w / 2 + 14, baseY - 26, w / 2 + 19, baseY - 7);
                } else if ("Van".equalsIgnoreCase(type)) {
                    g2.setColor(GoRide.NAVY);
                    g2.fillRoundRect(w / 2 - 36, baseY - 38, 72, 28, 10, 10);
                    g2.setColor(new Color(0xBF, 0xDB, 0xFE));
                    g2.fillRoundRect(w / 2 + 12, baseY - 32, 18, 12, 4, 4);
                    g2.setColor(GoRide.ORANGE);
                    g2.fillOval(w / 2 - 26, baseY - 12, 13, 13);
                    g2.fillOval(w / 2 + 12, baseY - 12, 13, 13);
                } else {
                    g2.setColor(GoRide.NAVY);
                    g2.fillRoundRect(w / 2 - 36, baseY - 26, 72, 16, 8, 8);
                    g2.fillRoundRect(w / 2 - 22, baseY - 38, 44, 14, 7, 7);
                    g2.setColor(GoRide.ORANGE);
                    g2.fillOval(w / 2 - 26, baseY - 12, 13, 13);
                    g2.fillOval(w / 2 + 13, baseY - 12, 13, 13);
                }
            }
        };
        panel.setPreferredSize(new Dimension(width, height));
        panel.setOpaque(false);
        return panel;
    }
}

class GoRideAppFrame extends JFrame {
    static final String SCREEN_AUTH = "AUTH";
    static final String SCREEN_CUSTOMER = "CUSTOMER";
    static final String SCREEN_ADMIN = "ADMIN";

    private final BookingManager manager = new BookingManager();
    private final CardLayout rootLayout = new CardLayout();
    private final JPanel rootPanel = new JPanel(rootLayout);

    private final AuthContainerPanel authPanel;
    private final CustomerShellPanel customerPanel;
    private final AdminShellPanel adminPanel;

    private Customer loggedInCustomer;

    public GoRideAppFrame() {
        setTitle("GoRide – Vehicle Booking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 740);
        setMinimumSize(new Dimension(980, 640));
        setLocationRelativeTo(null);

        authPanel = new AuthContainerPanel(this, manager);
        customerPanel = new CustomerShellPanel(this, manager);
        adminPanel = new AdminShellPanel(this, manager);

        rootPanel.add(authPanel, SCREEN_AUTH);
        rootPanel.add(customerPanel, SCREEN_CUSTOMER);
        rootPanel.add(adminPanel, SCREEN_ADMIN);

        setContentPane(rootPanel);
        showAuthScreen("LOGIN");
    }

    void showAuthScreen(String mode) {
        loggedInCustomer = null;
        authPanel.setMode(mode);
        rootLayout.show(rootPanel, SCREEN_AUTH);
    }

    void loginAsCustomer(Customer customer) {
        this.loggedInCustomer = customer;
        customerPanel.setCustomer(customer);
        rootLayout.show(rootPanel, SCREEN_CUSTOMER);
    }

    void loginAsAdmin() {
        this.loggedInCustomer = null;
        adminPanel.refreshAll();
        rootLayout.show(rootPanel, SCREEN_ADMIN);
    }

    Customer getLoggedInCustomer() {
        return loggedInCustomer;
    }
}

class AuthContainerPanel extends JPanel {
    static final String CARD_LOGIN = "LOGIN";
    static final String CARD_REGISTER = "REGISTER";
    static final String CARD_ADMIN_LOGIN = "ADMIN_LOGIN";

    private final GoRideAppFrame frame;
    private final BookingManager manager;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel rightCards = new JPanel(cardLayout);

    private JTextField loginUserField;
    private JPasswordField loginPassField;

    private JTextField regFullNameField;
    private JTextField regEmailField;
    private JTextField regPhoneField;
    private JTextField regUsernameField;
    private JPasswordField regPasswordField;
    private JPasswordField regConfirmPasswordField;

    private JTextField adminUserField;
    private JPasswordField adminPassField;

    public AuthContainerPanel(GoRideAppFrame frame, BookingManager manager) {
        this.frame = frame;
        this.manager = manager;
        setLayout(new GridLayout(1, 2));
        setBackground(GoRide.BG_LIGHT);

        add(buildLeftHeroSection());
        add(buildRightFormSection());
    }

    void setMode(String mode) {
        if ("REGISTER".equals(mode)) {
            cardLayout.show(rightCards, CARD_REGISTER);
        } else if ("ADMIN_LOGIN".equals(mode)) {
            cardLayout.show(rightCards, CARD_ADMIN_LOGIN);
        } else {
            cardLayout.show(rightCards, CARD_LOGIN);
        }
    }

    private JPanel buildLeftHeroSection() {
        JPanel left = new JPanel();
        left.setBackground(GoRide.NAVY);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(40, 44, 40, 44));

        JPanel logoRow = BrandArtwork.createBrandLogoPanel(true);
        logoRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel headline = new JLabel("Your Journey, Our Priority");
        headline.setFont(new Font("SansSerif", Font.BOLD, 28));
        headline.setForeground(Color.WHITE);
        headline.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea desc = new JTextArea(
                "Book reliable Tuk-Tuks, Bikes, Cars, and Vans in seconds with transparent per-KM pricing, " +
                "instant fare estimates, and live booking status tracking."
        );
        desc.setFont(GoRide.FONT_BODY);
        desc.setForeground(new Color(0xCB, 0xD5, 0xE1));
        desc.setBackground(GoRide.NAVY);
        desc.setEditable(false);
        desc.setFocusable(false);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setMaximumSize(new Dimension(440, 64));
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel heroImage = BrandArtwork.createHeroIllustrationPanel(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/Modern_sedan_car.jpg/640px-Modern_sedan_car.jpg"
        );
        heroImage.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel fleetNote = new JLabel("Tuk-Tuk • Bike • Car • Van  |  Transparent Fare Calculation");
        fleetNote.setFont(GoRide.FONT_SMALL);
        fleetNote.setForeground(GoRide.ORANGE);
        fleetNote.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(logoRow);
        left.add(Box.createVerticalStrut(26));
        left.add(headline);
        left.add(Box.createVerticalStrut(12));
        left.add(desc);
        left.add(Box.createVerticalStrut(24));
        left.add(heroImage);
        left.add(Box.createVerticalStrut(16));
        left.add(fleetNote);
        left.add(Box.createVerticalGlue());

        return left;
    }

    private JPanel buildRightFormSection() {
        JPanel rightWrapper = new JPanel(new GridBagLayout());
        rightWrapper.setBackground(GoRide.BG_LIGHT);
        rightWrapper.setBorder(new EmptyBorder(24, 32, 24, 32));

        rightCards.setOpaque(false);
        rightCards.add(buildCustomerLoginCard(), CARD_LOGIN);
        rightCards.add(buildRegisterCard(), CARD_REGISTER);
        rightCards.add(buildAdminLoginCard(), CARD_ADMIN_LOGIN);

        rightWrapper.add(rightCards);
        return rightWrapper;
    }

    private JPanel buildCustomerLoginCard() {
        RoundedPanel card = new RoundedPanel(16, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(28, 32, 28, 32));
        card.setPreferredSize(new Dimension(430, 470));

        JLabel title = new JLabel("Customer Login");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Sign in with your username or email to book a ride");
        subtitle.setFont(GoRide.FONT_SMALL);
        subtitle.setForeground(GoRide.TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel userLbl = fieldLabel("Email or Username");
        loginUserField = styledTextField("nimal");

        JLabel passLbl = fieldLabel("Password");
        loginPassField = styledPasswordField("pass123");

        RoundedButton loginBtn = RoundedButton.primaryOrange("Login");
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginBtn.addActionListener((ActionEvent e) -> handleCustomerLogin());

        JPanel linksRow = new JPanel(new BorderLayout());
        linksRow.setOpaque(false);
        linksRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        linksRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton registerLink = linkButton("Create Account (Register)");
        registerLink.addActionListener(e -> cardLayout.show(rightCards, CARD_REGISTER));

        JButton adminLink = linkButton("Admin Login");
        adminLink.setForeground(GoRide.NAVY);
        adminLink.addActionListener(e -> cardLayout.show(rightCards, CARD_ADMIN_LOGIN));

        linksRow.add(registerLink, BorderLayout.WEST);
        linksRow.add(adminLink, BorderLayout.EAST);

        JLabel demoHint = new JLabel("Demo Customer: nimal / pass123  |  Admin: admin / admin123");
        demoHint.setFont(GoRide.FONT_SMALL);
        demoHint.setForeground(GoRide.TEXT_MUTED);
        demoHint.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(20));
        card.add(userLbl);
        card.add(Box.createVerticalStrut(6));
        card.add(loginUserField);
        card.add(Box.createVerticalStrut(14));
        card.add(passLbl);
        card.add(Box.createVerticalStrut(6));
        card.add(loginPassField);
        card.add(Box.createVerticalStrut(22));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(14));
        card.add(linksRow);
        card.add(Box.createVerticalStrut(16));
        card.add(demoHint);

        return card;
    }

    private JPanel buildRegisterCard() {
        RoundedPanel card = new RoundedPanel(16, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(22, 28, 22, 28));
        card.setPreferredSize(new Dimension(440, 610));

        JLabel title = new JLabel("Customer Registration");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        regFullNameField = styledTextField("");
        regEmailField = styledTextField("");
        regPhoneField = styledTextField("");
        regUsernameField = styledTextField("");
        regPasswordField = styledPasswordField("");
        regConfirmPasswordField = styledPasswordField("");

        RoundedButton registerBtn = RoundedButton.primaryOrange("Register");
        registerBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        registerBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerBtn.addActionListener(e -> handleCustomerRegistration());

        RoundedButton backBtn = RoundedButton.outlineButton("Back to Login");
        backBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        backBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        backBtn.addActionListener(e -> cardLayout.show(rightCards, CARD_LOGIN));

        card.add(title);
        card.add(Box.createVerticalStrut(12));
        addLabeledInput(card, "Full Name", regFullNameField);
        addLabeledInput(card, "Email", regEmailField);
        addLabeledInput(card, "Phone Number", regPhoneField);
        addLabeledInput(card, "Username", regUsernameField);
        addLabeledInput(card, "Password", regPasswordField);
        addLabeledInput(card, "Confirm Password", regConfirmPasswordField);
        card.add(Box.createVerticalStrut(14));
        card.add(registerBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(backBtn);

        return card;
    }

    private JPanel buildAdminLoginCard() {
        RoundedPanel card = new RoundedPanel(16, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(28, 32, 28, 32));
        card.setPreferredSize(new Dimension(430, 450));

        JLabel title = new JLabel("Admin Portal Login");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Manage bookings, registered customers, and fleet rates");
        subtitle.setFont(GoRide.FONT_SMALL);
        subtitle.setForeground(GoRide.TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        adminUserField = styledTextField("admin");
        adminPassField = styledPasswordField("admin123");

        RoundedButton adminLoginBtn = RoundedButton.primaryNavy("Login to Admin Dashboard");
        adminLoginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        adminLoginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        adminLoginBtn.addActionListener(e -> handleAdminLogin());

        JButton backToCust = linkButton("Back to Customer Login");
        backToCust.setAlignmentX(Component.LEFT_ALIGNMENT);
        backToCust.addActionListener(e -> cardLayout.show(rightCards, CARD_LOGIN));

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(20));
        addLabeledInput(card, "Admin Username", adminUserField);
        addLabeledInput(card, "Password", adminPassField);
        card.add(Box.createVerticalStrut(20));
        card.add(adminLoginBtn);
        card.add(Box.createVerticalStrut(14));
        card.add(backToCust);

        return card;
    }

    private void handleCustomerLogin() {
        String user = loginUserField.getText().trim();
        String pass = new String(loginPassField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both email/username and password.", "Missing Credentials", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Customer customer = manager.authenticateCustomer(user, pass);
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "Invalid customer credentials. Please try again or register.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        loginPassField.setText("");
        JOptionPane.showMessageDialog(this, "Welcome back, " + customer.getFullName() + "!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
        frame.loginAsCustomer(customer);
    }

    private void handleCustomerRegistration() {
        String fullName = regFullNameField.getText().trim();
        String email = regEmailField.getText().trim();
        String phone = regPhoneField.getText().trim();
        String username = regUsernameField.getText().trim();
        String password = new String(regPasswordField.getPassword());
        String confirm = new String(regConfirmPasswordField.getPassword());

        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required. Please fill in every field.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Invalid Email", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (password.length() < 4) {
            JOptionPane.showMessageDialog(this, "Password must be at least 4 characters long.", "Weak Password", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Password and Confirm Password do not match.", "Password Mismatch", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (manager.isUsernameOrEmailTaken(username, email)) {
            JOptionPane.showMessageDialog(this, "That username or email is already registered.", "Duplicate Account", JOptionPane.ERROR_MESSAGE);
            return;
        }

        manager.registerCustomer(fullName, email, phone, username, password);
        regFullNameField.setText("");
        regEmailField.setText("");
        regPhoneField.setText("");
        regUsernameField.setText("");
        regPasswordField.setText("");
        regConfirmPasswordField.setText("");

        JOptionPane.showMessageDialog(this, "Account created successfully! You can now log in.", "Registration Complete", JOptionPane.INFORMATION_MESSAGE);
        loginUserField.setText(username);
        loginPassField.setText("");
        cardLayout.show(rightCards, CARD_LOGIN);
    }

    private void handleAdminLogin() {
        String user = adminUserField.getText().trim();
        String pass = new String(adminPassField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter admin username and password.", "Missing Credentials", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!manager.isAdminCredentials(user, pass)) {
            JOptionPane.showMessageDialog(this, "Invalid admin credentials.", "Access Denied", JOptionPane.ERROR_MESSAGE);
            return;
        }

        adminPassField.setText("");
        JOptionPane.showMessageDialog(this, "Admin authenticated successfully.", "Welcome Admin", JOptionPane.INFORMATION_MESSAGE);
        frame.loginAsAdmin();
    }

    private void addLabeledInput(JPanel parent, String labelText, JComponent field) {
        JLabel lbl = fieldLabel(labelText);
        parent.add(lbl);
        parent.add(Box.createVerticalStrut(4));
        parent.add(field);
        parent.add(Box.createVerticalStrut(9));
    }

    private static JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(GoRide.FONT_BODY_BOLD);
        lbl.setForeground(GoRide.TEXT_DARK);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private static JTextField styledTextField(String initial) {
        JTextField tf = new JTextField(initial);
        tf.setFont(GoRide.FONT_BODY);
        tf.setForeground(GoRide.TEXT_DARK);
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GoRide.BORDER_SOFT, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return tf;
    }

    private static JPasswordField styledPasswordField(String initial) {
        JPasswordField pf = new JPasswordField(initial);
        pf.setFont(GoRide.FONT_BODY);
        pf.setForeground(GoRide.TEXT_DARK);
        pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        pf.setAlignmentX(Component.LEFT_ALIGNMENT);
        pf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GoRide.BORDER_SOFT, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return pf;
    }

    private static JButton linkButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(GoRide.FONT_BODY_BOLD);
        btn.setForeground(GoRide.ORANGE);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMargin(new Insets(2, 0, 2, 0));
        return btn;
    }
}

class CustomerShellPanel extends JPanel {
    static final String TAB_DASHBOARD = "DASHBOARD";
    static final String TAB_BOOK_RIDE = "BOOK_RIDE";
    static final String TAB_MY_BOOKINGS = "MY_BOOKINGS";
    static final String TAB_PROFILE = "PROFILE";

    private final GoRideAppFrame frame;
    private final BookingManager manager;
    private final CardLayout contentLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(contentLayout);

    private Customer activeCustomer;

    private JLabel welcomeLabel;
    private JLabel totalBookingsStatLabel;
    private JLabel pendingBookingsStatLabel;
    private DefaultTableModel recentTableModel;

    private JComboBox<String> vehicleCombo;
    private JTextField pickupField;
    private JTextField destinationField;
    private JTextField distanceField;
    private JLabel estimatedFareValueLabel;
    private final List<JPanel> selectableVehicleCards = new ArrayList<>();

    private DefaultTableModel myBookingsModel;
    private JTable myBookingsTable;

    private JTextField profileNameField;
    private JTextField profileEmailField;
    private JTextField profilePhoneField;
    private JLabel profileUsernameLabel;

    public CustomerShellPanel(GoRideAppFrame frame, BookingManager manager) {
        this.frame = frame;
        this.manager = manager;
        setLayout(new BorderLayout());
        setBackground(GoRide.BG_LIGHT);

        add(buildSidebar(), BorderLayout.WEST);

        contentArea.setBackground(GoRide.BG_LIGHT);
        contentArea.setBorder(new EmptyBorder(24, 28, 24, 28));
        contentArea.add(buildDashboardView(), TAB_DASHBOARD);
        contentArea.add(buildBookRideView(), TAB_BOOK_RIDE);
        contentArea.add(buildMyBookingsView(), TAB_MY_BOOKINGS);
        contentArea.add(buildProfileView(), TAB_PROFILE);

        add(contentArea, BorderLayout.CENTER);
    }

    void setCustomer(Customer customer) {
        this.activeCustomer = customer;
        refreshAllViews();
        contentLayout.show(contentArea, TAB_DASHBOARD);
    }

    private void refreshAllViews() {
        if (activeCustomer == null) {
            return;
        }
        welcomeLabel.setText("Welcome back, " + activeCustomer.getFullName());
        profileNameField.setText(activeCustomer.getFullName());
        profileEmailField.setText(activeCustomer.getEmail());
        profilePhoneField.setText(activeCustomer.getPhoneNumber());
        profileUsernameLabel.setText("Username: @" + activeCustomer.getUsername());

        List<Booking> mine = manager.getBookingsForCustomer(activeCustomer.getUsername());
        int total = mine.size();
        int pending = 0;
        for (Booking b : mine) {
            if ("Pending".equalsIgnoreCase(b.getStatus())) {
                pending++;
            }
        }
        totalBookingsStatLabel.setText(String.valueOf(total));
        pendingBookingsStatLabel.setText(String.valueOf(pending));

        recentTableModel.setRowCount(0);
        int limit = Math.min(5, mine.size());
        for (int i = 0; i < limit; i++) {
            Booking b = mine.get(i);
            recentTableModel.addRow(new Object[]{
                    b.getBookingId(),
                    b.getVehicleType(),
                    b.getPickup() + " -> " + b.getDestination(),
                    String.format(Locale.US, "Rs. %.2f", b.getFare()),
                    b.getStatus()
            });
        }

        myBookingsModel.setRowCount(0);
        for (Booking b : mine) {
            myBookingsModel.addRow(new Object[]{
                    b.getBookingId(),
                    b.getVehicleType(),
                    b.getPickup(),
                    b.getDestination(),
                    String.format(Locale.US, "%.1f KM", b.getDistanceKm()),
                    String.format(Locale.US, "Rs. %.2f", b.getFare()),
                    b.getStatus()
            });
        }

        recalculateFarePreview();
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(235, 0));
        side.setBackground(GoRide.NAVY);
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(24, 18, 24, 18));

        JPanel brand = BrandArtwork.createBrandLogoPanel(true);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        side.add(brand);
        side.add(Box.createVerticalStrut(32));
        side.add(navButton("Dashboard", e -> {
            refreshAllViews();
            contentLayout.show(contentArea, TAB_DASHBOARD);
        }));
        side.add(Box.createVerticalStrut(8));
        side.add(navButton("Book a Ride", e -> {
            refreshAllViews();
            contentLayout.show(contentArea, TAB_BOOK_RIDE);
        }));
        side.add(Box.createVerticalStrut(8));
        side.add(navButton("My Bookings", e -> {
            refreshAllViews();
            contentLayout.show(contentArea, TAB_MY_BOOKINGS);
        }));
        side.add(Box.createVerticalStrut(8));
        side.add(navButton("Profile", e -> {
            refreshAllViews();
            contentLayout.show(contentArea, TAB_PROFILE);
        }));
        side.add(Box.createVerticalGlue());

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(GoRide.FONT_BODY_BOLD);
        logoutBtn.setForeground(new Color(0xFD, 0xBA, 0x74));
        logoutBtn.setBackground(GoRide.NAVY_LIGHT);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        logoutBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "You have been logged out.", "Logged Out", JOptionPane.INFORMATION_MESSAGE);
            frame.showAuthScreen("LOGIN");
        });

        side.add(logoutBtn);
        return side;
    }

    private JButton navButton(String label, java.awt.event.ActionListener listener) {
        JButton btn = new JButton(label);
        btn.setFont(GoRide.FONT_BODY_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(GoRide.NAVY);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setBorder(new EmptyBorder(10, 14, 10, 14));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(GoRide.NAVY_LIGHT);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(GoRide.NAVY);
            }
        });
        btn.addActionListener(listener);
        return btn;
    }

    private JPanel buildDashboardView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);
        headerRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        headerRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        welcomeLabel = new JLabel("Welcome back");
        welcomeLabel.setFont(GoRide.FONT_TITLE);
        welcomeLabel.setForeground(GoRide.NAVY);

        RoundedButton quickBookBtn = RoundedButton.primaryOrange("+ Book a Ride");
        quickBookBtn.addActionListener(e -> contentLayout.show(contentArea, TAB_BOOK_RIDE));

        headerRow.add(welcomeLabel, BorderLayout.WEST);
        headerRow.add(quickBookBtn, BorderLayout.EAST);

        JPanel statsRow = new JPanel(new GridLayout(1, 3, 16, 0));
        statsRow.setOpaque(false);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));
        statsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        totalBookingsStatLabel = new JLabel("0");
        pendingBookingsStatLabel = new JLabel("0");
        JLabel fleetStatLabel = new JLabel("4 Types");

        statsRow.add(statCard("Total Bookings", totalBookingsStatLabel, GoRide.NAVY));
        statsRow.add(statCard("Pending Rides", pendingBookingsStatLabel, GoRide.ORANGE));
        statsRow.add(statCard("Available Vehicles", fleetStatLabel, GoRide.SUCCESS_GREEN));

        JLabel vehiclesHeading = new JLabel("Available Vehicles");
        vehiclesHeading.setFont(GoRide.FONT_HEADING);
        vehiclesHeading.setForeground(GoRide.NAVY);
        vehiclesHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel cardsRow = new JPanel(new GridLayout(1, 4, 14, 0));
        cardsRow.setOpaque(false);
        cardsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 195));
        cardsRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (Vehicle v : manager.getVehicles()) {
            RoundedPanel vc = new RoundedPanel(12, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
            vc.setLayout(new BoxLayout(vc, BoxLayout.Y_AXIS));
            vc.setBorder(new EmptyBorder(10, 10, 10, 10));

            JPanel gfx = BrandArtwork.createVehicleGraphicPanel(v, 160, 82);
            gfx.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel vName = new JLabel(v.getType());
            vName.setFont(GoRide.FONT_SUBHEAD);
            vName.setForeground(GoRide.NAVY);
            vName.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel vFare = new JLabel(v.getFareFormulaText());
            vFare.setFont(GoRide.FONT_SMALL);
            vFare.setForeground(GoRide.ORANGE);
            vFare.setAlignmentX(Component.CENTER_ALIGNMENT);

            vc.add(gfx);
            vc.add(Box.createVerticalStrut(6));
            vc.add(vName);
            vc.add(Box.createVerticalStrut(2));
            vc.add(vFare);
            cardsRow.add(vc);
        }

        JLabel recentHeading = new JLabel("Recent Booking Information");
        recentHeading.setFont(GoRide.FONT_HEADING);
        recentHeading.setForeground(GoRide.NAVY);
        recentHeading.setAlignmentX(Component.LEFT_ALIGNMENT);

        recentTableModel = new DefaultTableModel(
                new String[]{"Booking ID", "Vehicle", "Route", "Fare", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable recentTable = createStyledTable(recentTableModel);
        JScrollPane recentScroll = new JScrollPane(recentTable);
        recentScroll.setBorder(new LineBorder(GoRide.BORDER_SOFT, 1, true));
        recentScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 165));
        recentScroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(headerRow);
        panel.add(Box.createVerticalStrut(18));
        panel.add(statsRow);
        panel.add(Box.createVerticalStrut(20));
        panel.add(vehiclesHeading);
        panel.add(Box.createVerticalStrut(10));
        panel.add(cardsRow);
        panel.add(Box.createVerticalStrut(20));
        panel.add(recentHeading);
        panel.add(Box.createVerticalStrut(8));
        panel.add(recentScroll);

        return panel;
    }

    private JPanel buildBookRideView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("Book a Ride");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Select a vehicle and enter your trip details for an instant fare estimate");
        subtitle.setFont(GoRide.FONT_SMALL);
        subtitle.setForeground(GoRide.TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel fleetGrid = new JPanel(new GridLayout(1, 4, 14, 0));
        fleetGrid.setOpaque(false);
        fleetGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 235));
        fleetGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] vehicleNames = new String[manager.getVehicles().size()];
        for (int i = 0; i < manager.getVehicles().size(); i++) {
            Vehicle v = manager.getVehicles().get(i);
            vehicleNames[i] = v.getType();

            RoundedPanel card = new RoundedPanel(14, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBorder(new EmptyBorder(10, 10, 10, 10));

            JPanel imgBox = BrandArtwork.createVehicleGraphicPanel(v, 165, 76);
            imgBox.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel nameLbl = new JLabel(v.getType());
            nameLbl.setFont(GoRide.FONT_SUBHEAD);
            nameLbl.setForeground(GoRide.NAVY);
            nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel startLbl = new JLabel(String.format(Locale.US, "Start: Rs. %.0f", v.getBaseFare()));
            startLbl.setFont(GoRide.FONT_SMALL);
            startLbl.setForeground(GoRide.TEXT_MUTED);
            startLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel rateLbl = new JLabel(String.format(Locale.US, "Rs. %.0f / KM", v.getRatePerKm()));
            rateLbl.setFont(GoRide.FONT_BODY_BOLD);
            rateLbl.setForeground(GoRide.ORANGE);
            rateLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

            RoundedButton selectBtn = RoundedButton.outlineButton("Select Vehicle");
            selectBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            selectBtn.addActionListener(e -> {
                vehicleCombo.setSelectedItem(v.getType());
                highlightSelectedVehicleCard(v.getType());
                recalculateFarePreview();
            });

            card.putClientProperty("vehicleType", v.getType());
            selectableVehicleCards.add(card);

            card.add(imgBox);
            card.add(Box.createVerticalStrut(6));
            card.add(nameLbl);
            card.add(startLbl);
            card.add(rateLbl);
            card.add(Box.createVerticalStrut(6));
            card.add(selectBtn);

            fleetGrid.add(card);
        }

        RoundedPanel formCard = new RoundedPanel(14, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        formCard.setLayout(new GridBagLayout());
        formCard.setBorder(new EmptyBorder(18, 22, 18, 22));
        formCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 240));
        formCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        pickupField = new JTextField();
        pickupField.setFont(GoRide.FONT_BODY);

        destinationField = new JTextField();
        destinationField.setFont(GoRide.FONT_BODY);

        distanceField = new JTextField("5.0");
        distanceField.setFont(GoRide.FONT_BODY);

        vehicleCombo = new JComboBox<>(vehicleNames);
        vehicleCombo.setFont(GoRide.FONT_BODY_BOLD);
        vehicleCombo.addActionListener(e -> {
            String sel = (String) vehicleCombo.getSelectedItem();
            if (sel != null) {
                highlightSelectedVehicleCard(sel);
            }
            recalculateFarePreview();
        });

        estimatedFareValueLabel = new JLabel("Rs. 450.00");
        estimatedFareValueLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        estimatedFareValueLabel.setForeground(GoRide.ORANGE);

        DocumentListener fareUpdater = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                recalculateFarePreview();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                recalculateFarePreview();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                recalculateFarePreview();
            }
        };
        distanceField.getDocument().addDocumentListener(fareUpdater);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        formCard.add(boldLabel("Pickup Location"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.3;
        formCard.add(pickupField, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.2;
        formCard.add(boldLabel("Destination"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.3;
        formCard.add(destinationField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formCard.add(boldLabel("Distance (KM)"), gbc);

        gbc.gridx = 1;
        formCard.add(distanceField, gbc);

        gbc.gridx = 2;
        formCard.add(boldLabel("Vehicle Type"), gbc);

        gbc.gridx = 3;
        formCard.add(vehicleCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formCard.add(boldLabel("Estimated Fare"), gbc);

        gbc.gridx = 1;
        formCard.add(estimatedFareValueLabel, gbc);

        RoundedButton bookNowBtn = RoundedButton.primaryOrange("Book Now");
        bookNowBtn.addActionListener(e -> handleBookNow());

        gbc.gridx = 3;
        gbc.anchor = GridBagConstraints.EAST;
        formCard.add(bookNowBtn, gbc);

        highlightSelectedVehicleCard(vehicleNames[0]);

        panel.add(title);
        panel.add(Box.createVerticalStrut(4));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(14));
        panel.add(fleetGrid);
        panel.add(Box.createVerticalStrut(16));
        panel.add(formCard);

        return panel;
    }

    private void highlightSelectedVehicleCard(String vehicleType) {
        for (JPanel p : selectableVehicleCards) {
            Object tag = p.getClientProperty("vehicleType");
            boolean match = vehicleType.equals(tag);
            p.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(match ? GoRide.ORANGE : GoRide.BORDER_SOFT, match ? 2 : 1, true),
                    new EmptyBorder(10, 10, 10, 10)
            ));
            p.repaint();
        }
    }

    private void recalculateFarePreview() {
        if (vehicleCombo == null || distanceField == null || estimatedFareValueLabel == null) {
            return;
        }
        String type = (String) vehicleCombo.getSelectedItem();
        if (type == null) {
            return;
        }
        String rawDist = distanceField.getText().trim();
        double dist = 0.0;
        try {
            if (!rawDist.isEmpty()) {
                dist = Double.parseDouble(rawDist);
            }
        } catch (NumberFormatException ignored) {
            dist = 0.0;
        }
        if (dist < 0) {
            dist = 0.0;
        }
        double fare = manager.calculateEstimatedFare(type, dist);
        estimatedFareValueLabel.setText(String.format(Locale.US, "Rs. %.2f", fare));
    }

    private void handleBookNow() {
        if (activeCustomer == null) {
            return;
        }
        String pickup = pickupField.getText().trim();
        String destination = destinationField.getText().trim();
        String distText = distanceField.getText().trim();
        String vehicleType = (String) vehicleCombo.getSelectedItem();

        if (pickup.isEmpty() || destination.isEmpty() || distText.isEmpty() || vehicleType == null) {
            JOptionPane.showMessageDialog(this, "Please fill in Pickup Location, Destination, and Distance (KM).", "Incomplete Booking", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double distanceKm;
        try {
            distanceKm = Double.parseDouble(distText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric distance in KM (e.g., 5.5).", "Invalid Distance", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (distanceKm <= 0) {
            JOptionPane.showMessageDialog(this, "Distance must be greater than 0 KM.", "Invalid Distance", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Booking created = manager.createBooking(activeCustomer, vehicleType, pickup, destination, distanceKm);

        String summary = String.format(Locale.US,
                "Booking Confirmed (Pending Driver Assignment)\n\n" +
                "Booking ID: %s\n" +
                "Customer: %s (%s)\n" +
                "Vehicle Type: %s\n" +
                "Pickup: %s\n" +
                "Destination: %s\n" +
                "Distance: %.1f KM\n" +
                "Estimated Fare: Rs. %.2f\n" +
                "Status: %s",
                created.getBookingId(),
                activeCustomer.getFullName(),
                activeCustomer.getPhoneNumber(),
                created.getVehicleType(),
                created.getPickup(),
                created.getDestination(),
                created.getDistanceKm(),
                created.getFare(),
                created.getStatus()
        );

        JOptionPane.showMessageDialog(this, summary, "Booking Confirmation – " + created.getBookingId(), JOptionPane.INFORMATION_MESSAGE);

        pickupField.setText("");
        destinationField.setText("");
        distanceField.setText("5.0");
        refreshAllViews();
        contentLayout.show(contentArea, TAB_MY_BOOKINGS);
    }

    private JPanel buildMyBookingsView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("My Bookings");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);

        RoundedButton cancelBtn = RoundedButton.dangerButton("Cancel Selected Pending Booking");
        cancelBtn.addActionListener(e -> handleCancelSelectedBooking());

        topRow.add(title, BorderLayout.WEST);
        topRow.add(cancelBtn, BorderLayout.EAST);

        myBookingsModel = new DefaultTableModel(
                new String[]{"Booking ID", "Vehicle", "Pickup", "Destination", "Distance", "Fare", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        myBookingsTable = createStyledTable(myBookingsModel);
        JScrollPane scroll = new JScrollPane(myBookingsTable);
        scroll.setBorder(new LineBorder(GoRide.BORDER_SOFT, 1, true));
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(topRow);
        panel.add(Box.createVerticalStrut(14));
        panel.add(scroll);
        return panel;
    }

    private void handleCancelSelectedBooking() {
        if (activeCustomer == null) {
            return;
        }
        int row = myBookingsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking from the table first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String bookingId = (String) myBookingsModel.getValueAt(row, 0);
        String status = (String) myBookingsModel.getValueAt(row, 6);

        if (!"Pending".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Only Pending bookings can be cancelled. Current status: " + status, "Cannot Cancel", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Cancel booking " + bookingId + "?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = manager.cancelBookingByCustomer(bookingId, activeCustomer.getUsername());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Booking " + bookingId + " has been cancelled.", "Booking Cancelled", JOptionPane.INFORMATION_MESSAGE);
                refreshAllViews();
            }
        }
    }

    private JPanel buildProfileView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("My Profile");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedPanel card = new RoundedPanel(14, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(24, 28, 24, 28));
        card.setMaximumSize(new Dimension(540, 340));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        profileUsernameLabel = new JLabel("Username: @user");
        profileUsernameLabel.setFont(GoRide.FONT_BODY_BOLD);
        profileUsernameLabel.setForeground(GoRide.ORANGE);
        profileUsernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        profileNameField = new JTextField();
        profileNameField.setFont(GoRide.FONT_BODY);
        profileNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        profileNameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        profileEmailField = new JTextField();
        profileEmailField.setFont(GoRide.FONT_BODY);
        profileEmailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        profileEmailField.setAlignmentX(Component.LEFT_ALIGNMENT);

        profilePhoneField = new JTextField();
        profilePhoneField.setFont(GoRide.FONT_BODY);
        profilePhoneField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        profilePhoneField.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedButton saveBtn = RoundedButton.primaryNavy("Save Profile Changes");
        saveBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        saveBtn.addActionListener(e -> {
            if (activeCustomer == null) {
                return;
            }
            String n = profileNameField.getText().trim();
            String em = profileEmailField.getText().trim();
            String ph = profilePhoneField.getText().trim();
            if (n.isEmpty() || em.isEmpty() || ph.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Full name, email, and phone number cannot be empty.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            activeCustomer.setFullName(n);
            activeCustomer.setEmail(em);
            activeCustomer.setPhoneNumber(ph);
            refreshAllViews();
            JOptionPane.showMessageDialog(this, "Profile details updated.", "Saved", JOptionPane.INFORMATION_MESSAGE);
        });

        card.add(profileUsernameLabel);
        card.add(Box.createVerticalStrut(14));
        card.add(boldLabel("Full Name"));
        card.add(Box.createVerticalStrut(4));
        card.add(profileNameField);
        card.add(Box.createVerticalStrut(10));
        card.add(boldLabel("Email"));
        card.add(Box.createVerticalStrut(4));
        card.add(profileEmailField);
        card.add(Box.createVerticalStrut(10));
        card.add(boldLabel("Phone Number"));
        card.add(Box.createVerticalStrut(4));
        card.add(profilePhoneField);
        card.add(Box.createVerticalStrut(18));
        card.add(saveBtn);

        panel.add(title);
        panel.add(Box.createVerticalStrut(16));
        panel.add(card);
        return panel;
    }

    private static JPanel statCard(String title, JLabel valueLabel, Color accent) {
        RoundedPanel card = new RoundedPanel(12, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel t = new JLabel(title);
        t.setFont(GoRide.FONT_SMALL);
        t.setForeground(GoRide.TEXT_MUTED);

        valueLabel.setFont(GoRide.FONT_STAT);
        valueLabel.setForeground(accent);

        card.add(t);
        card.add(Box.createVerticalStrut(6));
        card.add(valueLabel);
        return card;
    }

    private static JLabel boldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(GoRide.FONT_BODY_BOLD);
        lbl.setForeground(GoRide.TEXT_DARK);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    static JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(GoRide.FONT_BODY);
        table.setForeground(GoRide.TEXT_DARK);
        table.setRowHeight(30);
        table.setGridColor(GoRide.BORDER_SOFT);
        table.setSelectionBackground(new Color(0xFF, 0xF3, 0xE0));
        table.setSelectionForeground(GoRide.NAVY);

        JTableHeader header = table.getTableHeader();
        header.setFont(GoRide.FONT_BODY_BOLD);
        header.setBackground(GoRide.NAVY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 34));

        DefaultTableCellRenderer statusRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                String text = value == null ? "" : value.toString();
                if ("Confirmed".equalsIgnoreCase(text)) {
                    c.setForeground(GoRide.SUCCESS_GREEN);
                } else if ("Cancelled".equalsIgnoreCase(text)) {
                    c.setForeground(GoRide.DANGER_RED);
                } else if ("Pending".equalsIgnoreCase(text)) {
                    c.setForeground(GoRide.PENDING_AMBER);
                } else {
                    c.setForeground(isSelected ? GoRide.NAVY : GoRide.TEXT_DARK);
                }
                return c;
            }
        };

        int statusCol = model.findColumn("Status");
        if (statusCol >= 0) {
            table.getColumnModel().getColumn(statusCol).setCellRenderer(statusRenderer);
        }
        return table;
    }
}

class AdminShellPanel extends JPanel {
    static final String TAB_OVERVIEW = "OVERVIEW";
    static final String TAB_BOOKINGS = "BOOKINGS";
    static final String TAB_CUSTOMERS = "CUSTOMERS";
    static final String TAB_VEHICLES = "VEHICLES";

    private final GoRideAppFrame frame;
    private final BookingManager manager;
    private final CardLayout contentLayout = new CardLayout();
    private final JPanel contentArea = new JPanel(contentLayout);

    private JLabel totalBookingsLbl;
    private JLabel pendingBookingsLbl;
    private JLabel confirmedBookingsLbl;
    private JLabel totalCustomersLbl;

    private DefaultTableModel allBookingsModel;
    private JTable allBookingsTable;

    private DefaultTableModel customersModel;

    public AdminShellPanel(GoRideAppFrame frame, BookingManager manager) {
        this.frame = frame;
        this.manager = manager;
        setLayout(new BorderLayout());
        setBackground(GoRide.BG_LIGHT);

        add(buildSidebar(), BorderLayout.WEST);

        contentArea.setBackground(GoRide.BG_LIGHT);
        contentArea.setBorder(new EmptyBorder(24, 28, 24, 28));
        contentArea.add(buildOverviewView(), TAB_OVERVIEW);
        contentArea.add(buildManageBookingsView(), TAB_BOOKINGS);
        contentArea.add(buildManageCustomersView(), TAB_CUSTOMERS);
        contentArea.add(buildVehiclesView(), TAB_VEHICLES);

        add(contentArea, BorderLayout.CENTER);
    }

    void refreshAll() {
        List<Booking> all = manager.getAllBookings();
        int pending = 0;
        int confirmed = 0;
        for (Booking b : all) {
            if ("Pending".equalsIgnoreCase(b.getStatus())) {
                pending++;
            } else if ("Confirmed".equalsIgnoreCase(b.getStatus())) {
                confirmed++;
            }
        }

        totalBookingsLbl.setText(String.valueOf(all.size()));
        pendingBookingsLbl.setText(String.valueOf(pending));
        confirmedBookingsLbl.setText(String.valueOf(confirmed));
        totalCustomersLbl.setText(String.valueOf(manager.getCustomers().size()));

        allBookingsModel.setRowCount(0);
        for (Booking b : all) {
            allBookingsModel.addRow(new Object[]{
                    b.getBookingId(),
                    b.getCustomerName() + " (@" + b.getCustomerUsername() + ")",
                    b.getVehicleType(),
                    b.getPickup(),
                    b.getDestination(),
                    String.format(Locale.US, "%.1f KM", b.getDistanceKm()),
                    String.format(Locale.US, "Rs. %.2f", b.getFare()),
                    b.getStatus()
            });
        }

        customersModel.setRowCount(0);
        for (Customer c : manager.getCustomers()) {
            int count = manager.getBookingsForCustomer(c.getUsername()).size();
            customersModel.addRow(new Object[]{
                    c.getUsername(),
                    c.getFullName(),
                    c.getEmail(),
                    c.getPhoneNumber(),
                    count
            });
        }
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(235, 0));
        side.setBackground(GoRide.NAVY);
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(24, 18, 24, 18));

        JPanel brand = BrandArtwork.createBrandLogoPanel(true);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel adminBadge = new JLabel("ADMIN CONSOLE");
        adminBadge.setFont(GoRide.FONT_SMALL);
        adminBadge.setForeground(GoRide.ORANGE);
        adminBadge.setAlignmentX(Component.LEFT_ALIGNMENT);

        side.add(brand);
        side.add(Box.createVerticalStrut(4));
        side.add(adminBadge);
        side.add(Box.createVerticalStrut(26));
        side.add(sidebarBtn("Dashboard Overview", e -> {
            refreshAll();
            contentLayout.show(contentArea, TAB_OVERVIEW);
        }));
        side.add(Box.createVerticalStrut(8));
        side.add(sidebarBtn("Manage Bookings", e -> {
            refreshAll();
            contentLayout.show(contentArea, TAB_BOOKINGS);
        }));
        side.add(Box.createVerticalStrut(8));
        side.add(sidebarBtn("Manage Customers", e -> {
            refreshAll();
            contentLayout.show(contentArea, TAB_CUSTOMERS);
        }));
        side.add(Box.createVerticalStrut(8));
        side.add(sidebarBtn("View Vehicles", e -> contentLayout.show(contentArea, TAB_VEHICLES)));
        side.add(Box.createVerticalGlue());

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(GoRide.FONT_BODY_BOLD);
        logoutBtn.setForeground(new Color(0xFD, 0xBA, 0x74));
        logoutBtn.setBackground(GoRide.NAVY_LIGHT);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        logoutBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutBtn.addActionListener(e -> frame.showAuthScreen("LOGIN"));

        side.add(logoutBtn);
        return side;
    }

    private JButton sidebarBtn(String text, java.awt.event.ActionListener listener) {
        JButton btn = new JButton(text);
        btn.setFont(GoRide.FONT_BODY_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(GoRide.NAVY);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setBorder(new EmptyBorder(10, 14, 10, 14));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(GoRide.NAVY_LIGHT);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(GoRide.NAVY);
            }
        });
        btn.addActionListener(listener);
        return btn;
    }

    private JPanel buildOverviewView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("Admin Dashboard Overview");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 108));
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);

        totalBookingsLbl = new JLabel("0");
        pendingBookingsLbl = new JLabel("0");
        confirmedBookingsLbl = new JLabel("0");
        totalCustomersLbl = new JLabel("0");

        stats.add(metricCard("Total Bookings", totalBookingsLbl, GoRide.NAVY));
        stats.add(metricCard("Pending", pendingBookingsLbl, GoRide.PENDING_AMBER));
        stats.add(metricCard("Confirmed", confirmedBookingsLbl, GoRide.SUCCESS_GREEN));
        stats.add(metricCard("Customers", totalCustomersLbl, GoRide.ORANGE));

        RoundedPanel quickCard = new RoundedPanel(14, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        quickCard.setLayout(new FlowLayout(FlowLayout.LEFT, 14, 14));
        quickCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 74));
        quickCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedButton goBookings = RoundedButton.primaryOrange("Manage All Bookings");
        goBookings.addActionListener(e -> {
            refreshAll();
            contentLayout.show(contentArea, TAB_BOOKINGS);
        });

        RoundedButton goCustomers = RoundedButton.primaryNavy("View Registered Customers");
        goCustomers.addActionListener(e -> {
            refreshAll();
            contentLayout.show(contentArea, TAB_CUSTOMERS);
        });

        quickCard.add(goBookings);
        quickCard.add(goCustomers);

        panel.add(title);
        panel.add(Box.createVerticalStrut(18));
        panel.add(stats);
        panel.add(Box.createVerticalStrut(20));
        panel.add(quickCard);

        return panel;
    }

    private JPanel buildManageBookingsView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        header.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Manage Bookings");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);

        RoundedButton confirmBtn = RoundedButton.successButton("Confirm Booking");
        confirmBtn.addActionListener(e -> updateSelectedStatus("Confirmed"));

        RoundedButton cancelBtn = RoundedButton.dangerButton("Cancel Booking");
        cancelBtn.addActionListener(e -> updateSelectedStatus("Cancelled"));

        actions.add(confirmBtn);
        actions.add(cancelBtn);

        header.add(title, BorderLayout.WEST);
        header.add(actions, BorderLayout.EAST);

        allBookingsModel = new DefaultTableModel(
                new String[]{"Booking ID", "Customer", "Vehicle", "Pickup", "Destination", "Distance", "Fare", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        allBookingsTable = CustomerShellPanel.createStyledTable(allBookingsModel);
        JScrollPane scroll = new JScrollPane(allBookingsTable);
        scroll.setBorder(new LineBorder(GoRide.BORDER_SOFT, 1, true));
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(header);
        panel.add(Box.createVerticalStrut(14));
        panel.add(scroll);
        return panel;
    }

    private void updateSelectedStatus(String newStatus) {
        int row = allBookingsTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a booking row first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String bookingId = (String) allBookingsModel.getValueAt(row, 0);
        boolean updated = manager.updateBookingStatusByAdmin(bookingId, newStatus);
        if (updated) {
            refreshAll();
            JOptionPane.showMessageDialog(this, "Booking " + bookingId + " status updated to " + newStatus + ".", "Status Updated", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private JPanel buildManageCustomersView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("Registered Customers");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        customersModel = new DefaultTableModel(
                new String[]{"Username", "Full Name", "Email", "Phone Number", "Bookings Count"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable custTable = CustomerShellPanel.createStyledTable(customersModel);
        JScrollPane scroll = new JScrollPane(custTable);
        scroll.setBorder(new LineBorder(GoRide.BORDER_SOFT, 1, true));
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(title);
        panel.add(Box.createVerticalStrut(14));
        panel.add(scroll);
        return panel;
    }

    private JPanel buildVehiclesView() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JLabel title = new JLabel("Fleet Vehicles & Pricing");
        title.setFont(GoRide.FONT_TITLE);
        title.setForeground(GoRide.NAVY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel grid = new JPanel(new GridLayout(2, 2, 16, 16));
        grid.setOpaque(false);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (Vehicle v : manager.getVehicles()) {
            RoundedPanel card = new RoundedPanel(14, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
            card.setLayout(new BorderLayout(14, 0));
            card.setBorder(new EmptyBorder(16, 18, 16, 18));

            JPanel gfx = BrandArtwork.createVehicleGraphicPanel(v, 130, 90);
            card.add(gfx, BorderLayout.WEST);

            JPanel info = new JPanel();
            info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
            info.setOpaque(false);

            JLabel name = new JLabel(v.getType());
            name.setFont(GoRide.FONT_HEADING);
            name.setForeground(GoRide.NAVY);

            JLabel formula = new JLabel("Fare: " + v.getFareFormulaText());
            formula.setFont(GoRide.FONT_BODY_BOLD);
            formula.setForeground(GoRide.ORANGE);

            JLabel cap = new JLabel("Capacity: up to " + v.getPassengerCapacity() + " passengers");
            cap.setFont(GoRide.FONT_SMALL);
            cap.setForeground(GoRide.TEXT_MUTED);

            JLabel desc = new JLabel(v.getDescription());
            desc.setFont(GoRide.FONT_SMALL);
            desc.setForeground(GoRide.TEXT_DARK);

            info.add(name);
            info.add(Box.createVerticalStrut(4));
            info.add(formula);
            info.add(Box.createVerticalStrut(4));
            info.add(cap);
            info.add(Box.createVerticalStrut(4));
            info.add(desc);

            card.add(info, BorderLayout.CENTER);
            grid.add(card);
        }

        panel.add(title);
        panel.add(Box.createVerticalStrut(16));
        panel.add(grid);
        return panel;
    }

    private static JPanel metricCard(String label, JLabel value, Color color) {
        RoundedPanel card = new RoundedPanel(12, GoRide.CARD_WHITE, GoRide.BORDER_SOFT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel l = new JLabel(label);
        l.setFont(GoRide.FONT_SMALL);
        l.setForeground(GoRide.TEXT_MUTED);

        value.setFont(GoRide.FONT_STAT);
        value.setForeground(color);

        card.add(l);
        card.add(Box.createVerticalStrut(6));
        card.add(value);
        return card;
    }
}