class LL
{
    Node head;
    

    
    class Node{
        String data;
        Node next;
        

        Node (String data){
          this.data = data;
          this.next = null;
          
        }
    }
    //add first
    public void addFirst(String data){
          
        Node newNode = new Node(data);
      
        if(head == null){
            head = newNode;
            return;
        }
        
        newNode.next = head;
        head = newNode;
    }
    //add last
     public void addLast(String data){
          
        Node newNode = new Node(data);
      
        if(head == null){
            head = newNode;
            return;
        }
        
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
           currNode.next = newNode; 

        }

        //add any position
        public void addAnyposition(String data, int position){
            Node newNode = new Node(data);
            if(position < 0){
                System.out.println("Invalid Position");
                return;
            }
            if(position == 0){
                newNode.next = head;
                head =  newNode;
            }
            Node currNode = head;
            int index = 0;
            while(currNode != null){
                  if(index == position - 1){
                    break;
                }
                currNode = currNode.next;
                index++;
              
            }
            if(currNode == null){
                System.out.println("Position out of bond");
                return;
            }
            newNode.next = currNode.next;
            currNode.next = newNode;
        }
        public void printList(){
            if(head == null){
                System.out.println("List is empty");
                return;
            }
            Node currNode = head;
            while(currNode != null){
                System.out.print(currNode.data + " -> ");
                currNode = currNode.next;
            }
            System.out.println("Null");
        }

        //delete first
        public void deleteFirst(){
            if(head == null){
                System.out.println("The List is empty");
                return;
            }
            
            head = head.next;
        }

        //delete last
        public void deleteLast(){
            if(head == null){
                System.out.println("list empty");
                return;
            }
            
            if(head.next == null){
                head =null;
                return;
            }
            Node secondLast = head;
            Node LastNode = head.next;
            while(LastNode.next != null){
                LastNode = LastNode.next;
                secondLast = secondLast.next;
            }
            secondLast.next = null;
        }
       
        // delete at any position
        public void deleteFromPosition(int position){
            if(head == null){
                System.out.println("List is empty");
                return;
            }
            //size--;
            if(position == 0){
              head = head.next;
              return;
            }
            Node currNode = head;
            for(int i = 0; i<position-1 && currNode != null; i++)
                currNode = currNode.next;
                if(currNode == null || currNode.next == null){
                    System.out.println("Position out of bound");
                    return;
                }

            currNode.next = currNode.next.next;
        }


        // public boolean searchData(String data){
        //     Node currNode = head;
        //     while(currNode != null){
        //         if(currNode.data == data){
        //             return true;
        //         }

        //     }
        //     return false;
        // }


        
    public static void main(String[] args) {
        LL list = new LL();
       list.addFirst("a");
        list.addFirst("is");
        list.printList();

       list.addLast("List");
       list.printList();

       list.addFirst("Binod");
       list.printList();

       list.deleteFirst();
       list.printList();

    //    list.deleteLast();
    //    list.printList();

       list.addAnyposition("Bino",0);
       list.printList();

       list.deleteFromPosition(3);
       list.printList();


      


    }
}
