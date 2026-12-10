public class Adatok {
    private int lvl;
    private int points;
    private int allMines;
    private int mapSize;
    private int money;
    private boolean activeAbility;

    public Adatok(int lvl,int points, int allMines, int mapSize, int money, boolean activeAbility) {
        this.points = points;
        this.allMines = allMines;
        this.mapSize = mapSize;
        this.money = money;
        this.activeAbility = activeAbility;
    }

    public int getLvl() {
        return lvl;
    }

    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getAllMines() {
        return allMines;
    }

    public void setAllMines(int allMines) {
        this.allMines = allMines;
    }

    public int getMapSize() {
        return mapSize;
    }

    public void setMapSize(int mapSize) {
        this.mapSize = mapSize;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public boolean isActiveAbility() {
        return activeAbility;
    }

    public void setActiveAbility(boolean activeAbility) {
        this.activeAbility = activeAbility;
    }
    public void _mapSize(){
        this.mapSize = Math.round(lvl/10);
        setMapSize(mapSize);
    }
    public void _lvlup(){
        double counter = (this.mapSize/0.4);
        int maxLvlUp = 2;
    }
}

