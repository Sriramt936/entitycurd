package com.example.sri;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/soo")
@CrossOrigin("*")
public class controller {
  @GetMapping("/hi")
  String getname() {
    return "sriram hi";
  }

  @Autowired
  Serviceinterface service;

  @GetMapping("/getentity")
  public List<Entity> getentity() {
    return service.entitiall();
  }

  @GetMapping("/getid")
  public Entity getid(@PathVariable Long id) {
    return  service.entityById(id);

  }
 @GetMapping("/page")
   public List <Entity> page (@RequestParam (defaultValue = "0") int page ,
                              @RequestParam (defaultValue = "5")int size){
    return service.getentitypage(PageRequest.of(page, size)).getContent();
 }

  @PostMapping ("/save")
  public  Entity save(@RequestBody Entity entit){
    return service.createentity(entit);
  }
  @PutMapping("/update")
    public ResponseEntity<Entity>update(@PathVariable Long id ,  @RequestBody Entity entit){
          Entity update= service.updateentity(id,entit);
          return (update!=null)? ResponseEntity .ok (update):ResponseEntity.notFound().build();
//    return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/delete")
   public ResponseEntity<Entity>deleteEntity(@PathVariable Long id ){
   service.deleteentity(id);
   return ResponseEntity.noContent().build();
  }
}
