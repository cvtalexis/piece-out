package main.vue.scenes;

public enum  GameState {
    MENU,
    ACCOUNT,
    PUZZLE,
    CREATE,
    SETTINGS;

    private static GameState currentState = MENU;

    public static GameState getCurrentState() {
        return currentState;
    }

    public static void setCurrentState(GameState currentState) {
        GameState.currentState = currentState;
    }
    
}