package org.example.MultiThreadMe.GeminiAssesment.daytwo.phase2_re;

public class Produser implements Worker {

	String name;
	final TaskQueue sharedResource;

	public Produser(String name, TaskQueue sharedResource) {
		this.name = name;
		this.sharedResource = sharedResource;
	}

	void produce() {
		sharedResource.Produce(new Task(this.name));
	}

	@Override
	public void doWork() {
		produce();
	}
}
