import java.util.Scanner;

class JosephusProblem {

    public static int findWinner(int n, int m) {
        int result = 0; // J(1, m) = 0

        for (int i = 2; i <= n; i++) {
            result = (result + m) % i;
        }
        //J(n,m)=(J(n-1,m)+m)%n
        //n là số ban đầu
        //m là số loại

        return result + 1; // vì đánh số từ 1
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so kien N: ");
        int n = sc.nextInt();

        System.out.print("Nhap so M: ");
        int m = sc.nextInt();

        int winner = findWinner(n, m);

        System.out.println("Chu kien nhan qua la: " + winner);

        sc.close();
    }
}