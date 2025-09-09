package binarytree;


public class Main {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        /*
                            17
                         /     \
                       /        \
                     12          65
                   /     \     /    \
                  6      8  45      75
                /          /  \    /
               2         35   47 73
        Gambar diatas merupakan representasi dari binary
        tree dari main class sebelum di delete().
        */

        BinaryTree binaryTree = new BinaryTree();
        binaryTree.insertTree(17); // root
        binaryTree.insertTree(12); // root genap
        binaryTree.insertTree(8);
        binaryTree.insertTree(6);
        binaryTree.insertTree(2);

        binaryTree.insertTree(65); // root ganjil
        binaryTree.insertTree(45);
        binaryTree.insertTree(75);
        binaryTree.insertTree(35);
        binaryTree.insertTree(47);
        binaryTree.insertTree(73);

        System.out.println("Hasil pencarian nilai 12: " + binaryTree.find(12).getValue());
        System.out.println("Nilai Minimum dalam tree: " + binaryTree.minimum());
        System.out.println("Nilai Maksimum dalam tree: " + binaryTree.maksimum());

        binaryTree.delete(12);
        System.out.println("---------------------");
        System.out.println("Setelah dihapus, pencarian nilai 12: " + binaryTree.find(12));
    }
}
