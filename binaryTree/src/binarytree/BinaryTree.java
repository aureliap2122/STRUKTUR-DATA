package binarytree;
public class BinaryTree {
    public Node root;
    public Node rootGenap;
    public Node rootGanjil;
    
    public BinaryTree() {
        root = null;
    }
    
    public void insertTree(int value) {
        Node node = new Node(value);
        // Memasukkan root pertama kali
        if(root == null) {
            root = node;
            rootGenap = root.leftChild;
            rootGanjil = root.rightChild;
        }
        // Apabila Data genap maka akan dimasukkan ke bagian kiri binary tree
        else if(value % 2 ==0) {
            if(rootGenap == null) {
                rootGenap = node;
            }
            else {
                Node current = rootGenap; // Mengarahkan node awal pada root genap
                Node parent; // Membuat node untuk membantu iterasi
                while(true) {
                    parent = current;
                    if(value < current.getValue()) {
                        current = current.leftChild;
                        if (current == null) {
                            parent.leftChild = node;
                            return;
                        }
                    } else {
                        current = current.rightChild;
                        if(current == null) {
                            parent.rightChild = node;
                            return;
                        }
                    }
                }
            }
        }
        // Apabila Data ganjil maka akan dimasukkan ke bagian kanan binary tree
        else {
            if(rootGanjil == null){
                rootGanjil = node;
            }
            else {
                Node current = rootGanjil; // Mengarahkan node awal pada root ganjil
                Node parent; // Membuat node untuk membantu iterasi
                while(true) {
                    parent = current;
                    if(value < current.getValue()) {
                        current = current.leftChild;
                        if(current == null) {
                            parent.leftChild = node;
                            return;
                        }
                    } else {
                        current = current.rightChild;
                        if(current == null) {
                            parent.rightChild = node;
                            return;
                        }
                    }
                }
            }
        }     
    }
    
    public Object minimum() {
        Node currentGanjil = null;
        Node currentGenap =null;
        Node lastGanjil=null;
        Node lastGenap=null;
        currentGenap = rootGenap;
        while(currentGenap != null) {
            lastGenap = currentGenap;
            currentGenap = currentGenap.leftChild;
        }
        currentGanjil = rootGanjil;
        while(currentGanjil != null) {
            lastGanjil = currentGanjil;
            currentGanjil = currentGanjil.leftChild;
        }
        if (lastGenap.getValue() > lastGanjil.getValue()){
            return lastGanjil.getValue();      
        }
        else if(lastGenap.getValue() < lastGanjil.getValue()) {
            return lastGenap.getValue();
        }
        else {
            return root.getValue();
        }
    }
    
    
    public Object maksimum() {
        Node currentGanjil = null;
        Node currentGenap =null;
        Node lastGanjil=null;
        Node lastGenap=null;
        currentGenap = rootGenap;
        while(currentGenap != null) {
            lastGenap = currentGenap;
            currentGenap = currentGenap.rightChild;
        }
        currentGanjil = rootGanjil;
        while(currentGanjil != null) {
            lastGanjil = currentGanjil;
            currentGanjil = currentGanjil.rightChild;
        }
        if (lastGenap.getValue() < lastGanjil.getValue()){
            return lastGanjil.getValue();
                
        }
        else if(lastGenap.getValue() > lastGanjil.getValue()) {
            return lastGenap.getValue();
        }
        else {
            return root.getValue();
        }
    }
    
    
    public Node find(int key) {
        //Jika binary tree belum terbuat
        if(root == null) {
            return null;
        }
        //Jika angka yang dicari berada di root
        else if (root.getValue() == key) {
            return root;
        }
        if (key % 2 == 0) {
            Node current = rootGenap;
        
            while(current.getValue() != key) {
                if(key < current.getValue()) {
                    current = current.leftChild;
                } else {
                    current = current.rightChild;
                }

                if(current == null) {
                    return null;
                }
            }
            
            return current;

        }else {
            Node current = rootGanjil;
        
            while(current.getValue() != key) {
                if(key < current.getValue()) {
                    current = current.leftChild;
                } else {
                    current = current.rightChild;
                }

                if(current == null) {
                    return null;
                }
            }
            
            return current;   
        }
    }
    
    
    public void delete(int val) {
        if(val % 2 == 0) {
            Node parent = null, child, temp= null;
            Node current = rootGenap;
            boolean found = false;

            if(rootGenap == null) {
                System.out.println("Binary Tree kosong");
            }
            while(current != null && !found) {
                if(current.getValue() == val) {
                    found = true;
                } else if(current.getValue() > val) {
                    parent = current;
                    current = current.leftChild;
                } else {
                    parent = current;
                    current = current.rightChild;
                }
            }
            if (!found) {
                System.out.println("Data tidak ditemukan");
            }else{
                if(current.leftChild != null && current.rightChild != null) {
                    temp = current;
                    parent = current;
                    current = current.rightChild;

                    while(current.leftChild!=null){
                        parent = current;
                        current= current.leftChild;
                    }
                    temp.setValue(current.getValue());
                }
                child = current.leftChild;
                if(child == null) {
                    child = current.rightChild;
                }
                if(current == rootGenap) {
                    rootGenap =child;
                }else if(parent.leftChild == current) {
                    parent.leftChild = child;
                }else {
                    parent.rightChild = child;
                }
            }
        } else {
            Node parent = null, child, temp= null;
            Node current = rootGanjil;
            boolean found = false;

            if(rootGanjil == null) {
                System.out.println("Binary Tree kosong");
            }
            while(current != null && !found) {
                if(current.getValue() == val) {
                    found = true;
                } else if(current.getValue() > val) {
                    parent = current;
                    current = current.leftChild;
                } else {
                    parent = current;
                    current = current.rightChild;
                }
            }
            if (!found) {
                System.out.println("Data tidak ditemukan");
            } else {
                if(current.leftChild != null && current.rightChild != null) {
                    temp = current;
                    parent = current;
                    current = current.rightChild;

                    while(current.leftChild != null) {
                        parent = current;
                        current= current.leftChild;
                    }
                    temp.setValue(current.getValue());
                }
                child = current.leftChild;
                if(child == null) {
                    child = current.rightChild;
                }
                if(current == rootGanjil) {
                    rootGanjil = child;
                }else if(parent.leftChild == current) {
                    parent.leftChild = child;
                } else {
                    parent.rightChild = child;
                }
            }
        }
    }
}
  
  

