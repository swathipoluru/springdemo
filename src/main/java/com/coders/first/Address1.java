package com.coders.first;

public class Address1 implements College {
	
		private int id; 
		private String name;
		
		public Address1() {
			super();
		}

		public Address1(int id, String name) {
			super();
			this.id = id;
			this.name = name;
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

		@Override
		public String toString() {
			return "Address2 [id=" + id + ", name=" + name + "]";
		}

		
	}



