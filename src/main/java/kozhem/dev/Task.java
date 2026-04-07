package kozhem.dev;

import org.springframework.stereotype.Component;

@Component
public class Task {
	private final String name;
	private final Long duration;
	
	 public Task(Long duration) {
		this.name = "task";
		this.duration = 60L;
	 }
	
}
