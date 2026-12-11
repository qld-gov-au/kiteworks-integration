### For deployment:

```shell
mvn release:prepare -Prelease
mvn release:perform -Prelease
mvn release:clean -Prelease
```

You may need to 'approve' what was pushed to central.sonatype.  https://central.sonatype.com/publishing

Please note that work proxies may interfere, so if hangs at publishing step.

```
Going to upload .../kiteworks_integration/target/checkout/target/central-publishing/central-bundle.zip
```

If this occurs, visit https://central.sonatype.com/publishing and manual upload the zip and manual publish.



