import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================
 *        BEHAVIORAL DESIGN PATTERNS - JAVA
 * ============================================================
 *
 * Patterns covered:
 *
 * 1. Mediator
 * 2. Observer
 * 3. State
 * 4. Strategy
 * 5. Template Method
 *
 * ============================================================
 */

public class BehavioralDesignPatterns {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("1. MEDIATOR PATTERN");
        System.out.println("=================================");
        mediatorExample();

        System.out.println("\n=================================");
        System.out.println("2. OBSERVER PATTERN");
        System.out.println("=================================");
        observerExample();

        System.out.println("\n=================================");
        System.out.println("3. STATE PATTERN");
        System.out.println("=================================");
        stateExample();

        System.out.println("\n=================================");
        System.out.println("4. STRATEGY PATTERN");
        System.out.println("=================================");
        strategyExample();

        System.out.println("\n=================================");
        System.out.println("5. TEMPLATE METHOD PATTERN");
        System.out.println("=================================");
        templateMethodExample();
    }


    // ============================================================
    // 1. MEDIATOR PATTERN
    // ============================================================
    //
    // Purpose:
    // Objects communicate through a central Mediator
    // instead of communicating directly with each other.
    //
    // Example:
    // Users communicate through a ChatRoom.
    //
    // ============================================================

    interface ChatMediator {
        void sendMessage(String message, User sender);
    }


    static class ChatRoom implements ChatMediator {

        private List<User> users = new ArrayList<>();

        public void addUser(User user) {
            users.add(user);
        }

        @Override
        public void sendMessage(String message, User sender) {

            for (User user : users) {

                // Don't send the message back to sender
                if (user != sender) {
                    user.receive(message);
                }
            }
        }
    }


    static class User {

        private String name;
        private ChatMediator mediator;

        public User(String name, ChatMediator mediator) {
            this.name = name;
            this.mediator = mediator;
        }

        public void send(String message) {

            System.out.println(name + " sends: " + message);

            mediator.sendMessage(message, this);
        }

        public void receive(String message) {

            System.out.println(name + " received: " + message);
        }
    }


    static void mediatorExample() {

        ChatRoom chatRoom = new ChatRoom();

        User samin = new User("Samin", chatRoom);
        User amin = new User("Amin", chatRoom);
        User rafi = new User("Rafi", chatRoom);

        chatRoom.addUser(samin);
        chatRoom.addUser(amin);
        chatRoom.addUser(rafi);

        samin.send("Hello everyone!");
    }


    // ============================================================
    // 2. OBSERVER PATTERN
    // ============================================================
    //
    // Purpose:
    // When one object changes, all registered observers
    // are automatically notified.
    //
    // Example:
    // YouTube channel → Subscribers
    //
    // ============================================================

    interface Observer {

        void update(String message);
    }


    static class Subscriber implements Observer {

        private String name;

        public Subscriber(String name) {
            this.name = name;
        }

        @Override
        public void update(String message) {

            System.out.println(
                    name + " received notification: " + message
            );
        }
    }


    static class YouTubeChannel {

        private List<Observer> subscribers = new ArrayList<>();


        public void subscribe(Observer observer) {

            subscribers.add(observer);
        }


        public void unsubscribe(Observer observer) {

            subscribers.remove(observer);
        }


        public void uploadVideo(String videoName) {

            System.out.println(
                    "\nNew video uploaded: " + videoName
            );

            notifyObservers(videoName);
        }


        private void notifyObservers(String videoName) {

            for (Observer observer : subscribers) {

                observer.update(
                        "New video: " + videoName
                );
            }
        }
    }


    static void observerExample() {

        YouTubeChannel channel = new YouTubeChannel();

        Subscriber samin = new Subscriber("Samin");
        Subscriber amin = new Subscriber("Amin");
        Subscriber rafi = new Subscriber("Rafi");

        channel.subscribe(samin);
        channel.subscribe(amin);
        channel.subscribe(rafi);

        channel.uploadVideo("Java Design Patterns");
    }


    // ============================================================
    // 3. STATE PATTERN
    // ============================================================
    //
    // Purpose:
    // An object's behavior changes depending on its
    // current internal state.
    //
    // Example:
    // Music Player:
    // Playing / Paused / Stopped
    //
    // ============================================================

    interface MusicState {

        void pressPlay();
    }


    static class PlayingState implements MusicState {

        @Override
        public void pressPlay() {

            System.out.println(
                    "Music is already playing."
            );
        }
    }


    static class PausedState implements MusicState {

        @Override
        public void pressPlay() {

            System.out.println(
                    "Resuming music."
            );
        }
    }


    static class StoppedState implements MusicState {

        @Override
        public void pressPlay() {

            System.out.println(
                    "Starting music."
            );
        }
    }


    static class MusicPlayer {

        private MusicState state;


        public MusicPlayer(MusicState state) {

            this.state = state;
        }


        public void setState(MusicState state) {

            this.state = state;
        }


        public void pressPlay() {

            state.pressPlay();
        }
    }


    static void stateExample() {

        MusicState stopped = new StoppedState();
        MusicState playing = new PlayingState();
        MusicState paused = new PausedState();


        MusicPlayer player = new MusicPlayer(stopped);

        // Current state = Stopped
        player.pressPlay();


        // Change state to Playing
        player.setState(playing);

        player.pressPlay();


        // Change state to Paused
        player.setState(paused);

        player.pressPlay();
    }


    // ============================================================
    // 4. STRATEGY PATTERN
    // ============================================================
    //
    // Purpose:
    // Defines multiple interchangeable algorithms and allows
    // us to choose one at runtime.
    //
    // Example:
    // Different payment methods:
    // Bkash / Card / Cash
    //
    // ============================================================

    interface PaymentStrategy {

        void pay(double amount);
    }


    static class BkashPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {

            System.out.println(
                    "Paid " + amount + " using Bkash."
            );
        }
    }


    static class CardPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {

            System.out.println(
                    "Paid " + amount + " using Card."
            );
        }
    }


    static class CashPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {

            System.out.println(
                    "Paid " + amount + " using Cash."
            );
        }
    }


    static class ShoppingCart {

        private PaymentStrategy strategy;


        public ShoppingCart(PaymentStrategy strategy) {

            this.strategy = strategy;
        }


        public void setStrategy(PaymentStrategy strategy) {

            this.strategy = strategy;
        }


        public void checkout(double amount) {

            strategy.pay(amount);
        }
    }


    static void strategyExample() {

        PaymentStrategy bkash = new BkashPayment();
        PaymentStrategy card = new CardPayment();


        // Initially use Bkash
        ShoppingCart cart = new ShoppingCart(bkash);

        cart.checkout(1000);


        // Change strategy at runtime
        cart.setStrategy(card);

        cart.checkout(1000);
    }


    // ============================================================
    // 5. TEMPLATE METHOD PATTERN
    // ============================================================
    //
    // Purpose:
    // Defines the skeleton of an algorithm in a superclass.
    // Subclasses customize specific steps.
    //
    // Example:
    // Making Tea and Coffee
    //
    // Both follow:
    //
    // Boil Water
    //      ↓
    // Add Ingredients
    //      ↓
    // Pour Into Cup
    //
    // But the ingredients are different.
    //
    // ============================================================

    static abstract class Beverage {


        // Template Method
        public final void makeBeverage() {

            boilWater();

            addIngredients();

            pourIntoCup();
        }


        private void boilWater() {

            System.out.println(
                    "Boiling water."
            );
        }


        // Subclasses must implement this
        protected abstract void addIngredients();


        private void pourIntoCup() {

            System.out.println(
                    "Pouring into cup."
            );
        }
    }


    static class Tea extends Beverage {

        @Override
        protected void addIngredients() {

            System.out.println(
                    "Adding tea leaves."
            );
        }
    }


    static class Coffee extends Beverage {

        @Override
        protected void addIngredients() {

            System.out.println(
                    "Adding coffee powder."
            );
        }
    }


    static void templateMethodExample() {

        System.out.println("Making Tea:");

        Tea tea = new Tea();

        tea.makeBeverage();


        System.out.println("\nMaking Coffee:");

        Coffee coffee = new Coffee();

        coffee.makeBeverage();
    }
}