package coziahr;

public class GameObjectFactory {

    public enum Type {
        A, B, C, D
    }

    public static GameObject create(Type type, int x, int y) {
        switch (type) {
            case A:
                Type_A_GameObject a = new Type_A_GameObject(x, y);
                a.setDefaultDirection(a.getDirection());
                return a;
            case B:
                Type_B_GameObject b = new Type_B_GameObject(x, y);
                b.setDefaultDirection(b.getDirection());
                return b;
            case C:
                Type_C_GameObject cobj = new Type_C_GameObject(x, y);
                cobj.setDefaultDirection(cobj.getDirection());
                return cobj;
            case D:
                Type_D_GameObject d = new Type_D_GameObject(x, y);
                d.setDefaultDirection(d.getDirection());
                return d;
            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}