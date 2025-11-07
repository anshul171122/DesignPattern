package Creational.Builder;

public class Student {


    private String name;
    private int age;
    private  String fatherName;
    private String school;
    private Student(studentBuilder studentBuilder)
    {
        this.name=studentBuilder.name;
        this.age=studentBuilder.age;
        this.fatherName=studentBuilder.fatherName;
        this.school=studentBuilder.school;
    }

    public static studentBuilder getBuilder(){
       return new studentBuilder();
    }
    public static class studentBuilder
    {
        private String name;
        private int age;
        private String fatherName;
        private String school;

        public studentBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public studentBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public studentBuilder setFatherName(String fatherName) {
            this.fatherName = fatherName;
            return this;
        }

        public studentBuilder setSchool(String school) {
            this.school = school;

            return this;
        }
         public Student build(){
            return new Student(this);
         }
    }
}
