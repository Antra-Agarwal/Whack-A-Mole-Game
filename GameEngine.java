import java.util.Random;

public class GameEngine implements Runnable {

    public static final int GRID_SIZE = 16;              
    public static final int GAME_LENGTH_SECONDS = 30;    
    private final WhackAMoleGame ui;
    private final Random rng = new Random();
    private final HoleOccupant[] holes = new HoleOccupant[GRID_SIZE];

    private volatile boolean running;
    private int timeRemaining;
    private int score;

    public GameEngine(WhackAMoleGame ui) {
        this.ui = ui;
    }

    public synchronized void startGame() {
        clearAllHoles();
        score = 0;
        timeRemaining = GAME_LENGTH_SECONDS;
        running = true;

        ui.updateScore(score);
        ui.updateTime(timeRemaining);
    }

    public synchronized void stopGame() {
        running = false;
    }

    public synchronized void whackHole(int index) {
        if (!running || index < 0 || index >= GRID_SIZE) {
            return;
        }

        HoleOccupant occupant = holes[index];
        if (occupant != null && occupant.isVisible()) {
            int change = occupant.whack();
            score += change;
            holes[index] = null;
            ui.showOccupantAt(index, null);
            ui.updateScore(score);
        }
    }

    @Override
    public void run() {
        System.out.println("GameEngine thread started");
        try {
            startGame();
            runGameLoop();
        } catch (InterruptedException e) {
            System.out.println("GameEngine interrupted, shutting down.");
            synchronized (this) {
                running = false;
            }
        }
    }

    private void runGameLoop() throws InterruptedException {
        while (isRunning() && timeRemaining > 0) {
            updateOccupants();
            maybeSpawnOccupant();
            ui.updateTime(timeRemaining);

            Thread.sleep(1000);  
            timeRemaining--;
        }

        synchronized (this) {
            running = false;
        }
        ui.handleGameOver(score);
    }

    private synchronized boolean isRunning() {
        return running;
    }

    private synchronized void updateOccupants() {
        for (int i = 0; i < GRID_SIZE; i++) {
            HoleOccupant occupant = holes[i];
            if (occupant != null) {
                occupant.tick();
                if (!occupant.isVisible()) {
                    clearHole(i);
                }
            }
        }
    }
    private synchronized void maybeSpawnOccupant() {
        if (!rng.nextBoolean()) {
            return;
        }

        final int MAX_TRIES = 10;

        for (int attempt = 0; attempt < MAX_TRIES; attempt++) {
            int index = rng.nextInt(GRID_SIZE);

            if (holes[index] == null || !holes[index].isVisible()) {
                HoleOccupant newOccupant = createRandomOccupant();
                holes[index] = newOccupant;
                ui.showOccupantAt(index, newOccupant);
                return;
            }
        }
    }

    private HoleOccupant createRandomOccupant() {
        int roll = rng.nextInt(100);

        if (roll < 70) {
            return new Mole();        
        } else if (roll < 90) {
            return new Bomb();        
        } else {
            return new BonusMole();  
        }
    }

    private void clearHole(int index) {
        holes[index] = null;
        ui.showOccupantAt(index, null);
    }
    
    private void clearAllHoles() {
        for (int i = 0; i < GRID_SIZE; i++) {
            holes[i] = null;
            ui.showOccupantAt(i, null);
        }
    }
}
