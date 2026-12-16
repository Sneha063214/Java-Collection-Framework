package Comparator_and_Comparable;

public class Student implements Comparable<Student>{
    public int age;
    public String name;
    public int weight;


    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public Student(String name, int age, int weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", weight=" + weight +
                '}'+'\n';
    }

    @Override
    public int compareTo(Student that) {
        //this method is called for current object
        //we will define our sorting logic

        //sort based on age
        if(this.age==that.age){
            return this.name.compareTo(that.name);
        }
        return this.age-that.age;
    }
}
