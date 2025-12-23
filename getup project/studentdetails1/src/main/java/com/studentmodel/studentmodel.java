
package com.studentmodel;


	public class studentmodel {

	    private int id;
	    private String name;
	    private int age;
	    private String department;
	    private String course;
	    private String city;

	    public studentmodel() {
	    }

	    public studentmodel(int id, String name, int age, String department , String course, String city) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	        this.setDepartment(department);
	        this.setCourse(course);
	        this.city = city;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public int getAge() {
	        return age;
	    }

	    public void setAge(int age) {
	        this.age = age;
	    }

	
	    public String getCity() {
	    	 return city;
	    }
	    public void setCity(String city) {
	    	this.city = city;
	    }

		public String getDepartment() {
			return department;
		}

		public void setDepartment(String department) {
			this.department = department;
		}

		public String getCourse() {
			return course;
		}

		public void setCourse(String course) {
			this.course = course;
		}

		
	}


