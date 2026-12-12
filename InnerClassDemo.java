class Outside {
    public void temperature() {
        System.out.println("its cold");
    }

    public class Inside {
        public void temp() {
            System.out.println("its warm here");
        }
    }
}

public class InnerClassDemo {
    public static void main(String[] args) {
        Outside out = new Outside();
        out.temperature();

        Outside.Inside in = out.new Inside();
        in.temp();
    }
}
