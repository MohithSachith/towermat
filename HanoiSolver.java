public class HanoiSolver {

    static void solve(int n, Tower start, Tower help, Tower end) {

        if (n == 0)
            return;

        solve(n - 1, start, end, help);

        int disk = start.pop();
        end.push(disk);

        System.out.println(
            "Move disk " + disk +
            " from Tower " + start.t +
            " to Tower " + end.t
        );

        solve(n - 1, help, start, end);
    }
}
