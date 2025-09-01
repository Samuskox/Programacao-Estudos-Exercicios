import java.math.BigInteger;

public class TwoSum {
    public static void main(String[] args) {

        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        
        addTwoNumber(l1,l2);
    }

    public static ListNode addTwoNumber(ListNode l1, ListNode l2){
        //System.out.println(number);
        String number1 = "";
        String number2 = "";
        while (l1 != null) {
            //System.out.println(l1.val);
            number1 += l1.val;
            //System.out.println(number1);
            l1 = l1.next;
        }

        number1 = reverseString(number1);
        while (l2 != null) {
            //System.out.println(l2.val);
            number2 += l2.val;
            //System.out.println(number1);
            l2 = l2.next;
        }
        number2 = reverseString(number2);
        //System.out.println(number1 + " " +  number2);
        BigInteger n1 = new BigInteger(number1);
        BigInteger n2 = new BigInteger(number2);

        //System.out.println(n1 + " " +  n2);
        
        BigInteger sumTwoN = n1.add(n2);
        //System.out.println(sumTwoN);
        String addTwoNumber = String.valueOf(sumTwoN);
        
        addTwoNumber = reverseString(addTwoNumber);

        StringBuilder twoNumber = new StringBuilder(addTwoNumber);
        
        ListNode result = getReversedList(twoNumber);
        
        
        return result;
    }

    public static String reverseString(String number){
        //System.out.println(number);
        //StringBuilder stringReverse = new StringBuilder();
        String reversed = "";
        for(int i = number.length() - 1; i >= 0; i--){
            Character n = number.charAt(i);
            reversed += n;
        }
        //System.out.println(reversed);
        return reversed;
    }

    public static ListNode getReversedList(StringBuilder number){

        if(number.length() == 0){
            //System.out.println("kkk to nao");
            return null;
        }
        
        String digit = "" + number.charAt(0);
        //System.out.println(digit);
        number = number.deleteCharAt(0);
        //BigInteger teste = new BigInteger()

        return new ListNode(Integer.parseInt(digit), getReversedList(number));
    }
}

class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
