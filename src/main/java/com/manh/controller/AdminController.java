package com.manh.controller;

import com.manh.model.SiteBackendGCSBucket;
import org.springframework.web.bind.annotation.*;

@RestController
public class AdminController {

    String GCS_STORAGE_BUCKET = "storage.googleapis.com/html_pages_lila";

    @PostMapping("/gcs_rollback")
    public String gcsRollback(@RequestBody SiteBackendGCSBucket siteBackendGCSBucket){
        this.GCS_STORAGE_BUCKET = siteBackendGCSBucket.getGcsBucketname();
        GCSBucketFileServerController.GCS_STORAGE_BUCKET = siteBackendGCSBucket.getGcsBucketname();;
        return GCSBucketFileServerController.GCS_STORAGE_BUCKET;
    }

    @GetMapping("/gcs_bucket")
    public String gcsBucket(){
        return GCSBucketFileServerController.GCS_STORAGE_BUCKET;
    }
}
