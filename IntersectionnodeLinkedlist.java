class Listnode {
    int data;
    Listnode next;
    Listnode(int x){
        data=x;
        next=null;
    }
}
public class IntersectionnodeLinkedlist {
    public static void main(String[] args) {
        Listnode intersection=new Listnode (118);
        intersection.next=new Listnode( 120);
        Listnode headA=new Listnode( 1);
        headA.next=new Listnode( 2);
        headA.next.next=new Listnode( 3);
        headA.next.next.next=new Listnode( 4);
        headA.next.next.next.next=new Listnode( 5);
        headA.next.next.next.next.next=intersection;
        Listnode headB=new Listnode( 6);
        headB.next=new Listnode( 7);
        headB.next.next=intersection;
        IntersectionnodeLinkedlist l=new IntersectionnodeLinkedlist();
        Listnode r=l.intersectnode(headA, headB);
        if ( r!=null) {
            System.out.println("intersection node:"+r.data);
            
        }
        else{
            System.out.println("Not found");
        }


        
    }

    
        public Listnode intersectnode(Listnode headA,Listnode headB){
            if ( headA==null||headB==null) return null;
            Listnode a=headA;
            Listnode b=headB;
            while ( a!=b) {
                a=(a==null)?headB:a.next;
                b=(b==null)?headA:b.next;
                
            }
            return a;
        }
    }
    

