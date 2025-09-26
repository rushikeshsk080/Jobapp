package com.SpringProject.firstjobapp.job;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/job")
public class JobController {


   public JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public ResponseEntity<List<Job>> findAll(){

       return  ResponseEntity.ok(jobService.findAll());


    }

    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody  Job job){
        jobService.createJob(job);

        return new ResponseEntity<>("job is created ok",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> findByID(@PathVariable Long id ){
        Job job = jobService.findById(id);

        if (job != null){
            return new ResponseEntity<>(job, HttpStatus.OK);
        }
        return new ResponseEntity(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/{id}")
    public  ResponseEntity <String> deleteJobById(@PathVariable  Long id){

       Boolean value = jobService.deleteJobById(id);

       if(value)
           return new ResponseEntity<>("deleted sucessfully ", HttpStatus.OK);

       return new ResponseEntity(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updateJob){

            boolean updated = jobService.updateJobById(id ,updateJob);

            if(updated) {
                return new ResponseEntity<>("Updated sucessfully", HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
