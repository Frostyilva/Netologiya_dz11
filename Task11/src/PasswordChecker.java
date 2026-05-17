public class PasswordChecker {
private int min = -1;
private int maxRep = -1;





    public void setMinLength(int min) {
        this.min=min ;
        if (min < 0) {
            throw new IllegalArgumentException ("Invalid min length, min length must be >= 0, you have " + min);
        }
    }

    public void setMaxRepeats(int maxRep) {
        this.maxRep =maxRep ;
        if (maxRep <= 1) {
            throw new IllegalArgumentException ("invalid max repeats");
        }
    }

    public boolean verify(String password) {
        if (min == -1 || maxRep == -1) {
            throw new IllegalStateException("Выставь настройки чекеру!");
        }

        if (password.length() < min) {
            return false;
        } else {
            int repeats = 1;
            for (int i = 1; i < password.length(); i++) {
                char cur = password.charAt(i);
                char prev = password.charAt(i - 1);

                if (cur == prev) {
                    repeats++;
                    if (repeats > maxRep) {
                        return false;
                    }
                } else {
                    repeats = 1;
                }

            }
            return true;
        }
    }
}
