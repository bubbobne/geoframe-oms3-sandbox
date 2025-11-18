# geoframe-oms3-sandbox

This repository contains a minimal GEOframe module created to do test, for example how the GEOframe/OMS3 console handles inputs and outputs.

The purpose of this module is not related to hydrology, but simply to verify that:

the OMS console can load the component

simple input/output wiring works correctly

primitive types (such as double) are handled properly

no HashMap or complex data structures are required for basic connections

This small test was useful to confirm that OMS3 modules do not need HashMaps for simple numerical flows:
a pair of @In double and @Out double variables is fully sufficient.

