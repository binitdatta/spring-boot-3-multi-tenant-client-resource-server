package com.manh.model;

import java.util.Objects;

public class SiteBackendGCSBucket {
    private String docSiteName;

    private String gcsBucketname;

    public SiteBackendGCSBucket(String docSiteName, String gcsBucketname) {
        this.docSiteName = docSiteName;
        this.gcsBucketname = gcsBucketname;
    }

    public SiteBackendGCSBucket() {
    }

    public String getDocSiteName() {
        return docSiteName;
    }

    public void setDocSiteName(String docSiteName) {
        this.docSiteName = docSiteName;
    }

    public String getGcsBucketname() {
        return gcsBucketname;
    }

    public void setGcsBucketname(String gcsBucketname) {
        this.gcsBucketname = gcsBucketname;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SiteBackendGCSBucket that = (SiteBackendGCSBucket) o;
        return Objects.equals(docSiteName, that.docSiteName) && Objects.equals(gcsBucketname, that.gcsBucketname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(docSiteName, gcsBucketname);
    }

    @Override
    public String toString() {
        return "SiteBackendGCSBucket{" +
                "docSiteName='" + docSiteName + '\'' +
                ", gcsBucketname='" + gcsBucketname + '\'' +
                '}';
    }
}
