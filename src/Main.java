//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        radar r= new radar();

        r.observe(new observation(
                "ABC1234",
                "22/7/2026",
                80,
                false,
                cartype.PRIVATE)
               );

        r.observe(new observation(
                "gaz753",
                "22/7/2026",
                80,
                true,
                cartype.TRUCK)
        );

        r.observe(new observation(
                "sob789",
                "22/7/2026",
                90,
                false,
                cartype.PRIVATE)
        );

        r.getfines();

        r.getviolatedrulescount();

    }
}