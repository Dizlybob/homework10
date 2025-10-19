public class Author {
        private String name;
        private String surname;

        public Author(String name, String surname) {
            this.name = name;
            this.surname = surname;
        }

        public String getName() {
            return name;
        }

        public String getSurname() {
            return surname;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        @Override
        public String toString() {
            return name + " " + surname;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (this.getClass() != other.getClass() || this == null || other == null) {
                return false;
            }
            Author a2 = (Author) other;
            return surname.equals(a2.surname) && name.equals(a2.name);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(surname,name);
        }
}