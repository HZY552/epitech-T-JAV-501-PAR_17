package Save;

public class Constants {

    public static class CT {
        public static final int FEUILLE = 2;
        public static final int FEU = 0;
        public static final int EAU = 1;

        public static float GetSpeed(int CT){
            switch (CT) {
                case FEUILLE:
                    return 8f;
                case FEU:
                    return 4f;
                case EAU:
                    return 6f;
                default:
                    return 0;
            }
        }
    }

    public static class Towers{
        public static final int BULBASAUR = 0;
        public static final int CHARMENDER = 1;
        public static final int SQUIRTLE = 2;

        public static String GetName(int towerType){
            switch (towerType) {
                case BULBASAUR:
                    return "Bulbasaur";
                case SQUIRTLE:
                    return "Squirtle";
                case CHARMENDER:
                    return "Charmender";
                default:
                    return "";
            }
        }
    }

    public static class Enemies {
        public static final int JAMES = 0;
        public static final int JESSIE = 1;
        public static final int TROCKETVELO = 2;
        public static final int GIOVANNI = 3;

        public static float GetSpeed(int ennemyType){
            switch (ennemyType) {
                case JAMES:
                    return 0.5f;
                case JESSIE:
                    return 1f;
                case TROCKETVELO:
                    return 1.2f;
                case GIOVANNI:
                    return 0.4f;
                default:
                    return 0;
            }
        }
    }
    
    public static class Direction {
        public static final int LEFT = 0;
        public static final int UP = 1;
        public static final int RIGHT = 2;
        public static final int DOWN = 3;
    }

    public static class Tiles {
        public static final int WATER_TILE = 0;
        public static final int GRASS_TILE = 1;
        public static final int ROAD_TILE = 2;
    }

}
