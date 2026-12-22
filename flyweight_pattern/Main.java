import java.util.*;

class TreeType {
    private String name;
    private String color;
    private String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(int x, int y) {
        System.out.println("Drawing tree: " + name + " at (" + x + ", " + y + ") with color " + color + " and texture " + texture);
    }
}

class Tree {
    // Keep changing
    private int x;
    private int y;
    private TreeType treeType;

    // // They are constant
    // private String name;
    // private String color;
    // private String texture;

    public Tree(int x, int y, TreeType treeType) {
        this.x = x;
        this.y = y;
        this.treeType = treeType;
    }

    public void draw() {
        treeType.draw(x, y);
    }
}

class TreeFactory {
    private static Map<String, TreeType> treeTypesMap = new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + " - " + color + " - " + texture;
        if (!treeTypesMap.containsKey(key)) {
            treeTypesMap.put(key, new TreeType(name, color, texture));
        }
        return treeTypesMap.get(key);
    }
}

class Forest {
    private List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, String color, String texture) {
        TreeType treeType = TreeFactory.getTreeType(name, color, texture);
        Tree tree = new Tree(x, y, treeType);
        trees.add(tree);
    }

    public void draw() {
        for (Tree tree : trees) {
            tree.draw();
        }
    }
}

class Main {
    public static void main(String[] args) {
        Forest forest = new Forest();

        // plant 1M trees
        for (int i = 0; i < 1000000; i++) {
            forest.plantTree(i, i, "Tree" + i, "Green", "Rough");
        }
        forest.draw();
    }
}