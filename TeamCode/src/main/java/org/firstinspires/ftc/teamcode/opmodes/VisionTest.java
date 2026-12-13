package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.teamcode.subsystems.Vision;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.List;
@TeleOp(name="Vision Test")
public class VisionTest extends LinearOpMode {
    private Vision vision = new Vision();

    @Override
    public void runOpMode() {
        telemetry.addLine("Run test");
        vision.initCams(hardwareMap);
        List<WebcamName> cameras = vision.getCameras();
        // we add the camera data to tele then updatre it
        telemetry.addData("camys Found", cameras.size());
        for (WebcamName w : cameras) {
            telemetry.addData("Detected Webcam", w.getDeviceName());
        }
        telemetry.addLine(vision.initAprilTagProcessor());
        telemetry.addLine(vision.initVisionPortal(hardwareMap));



        telemetry.update();

        telemetry.addLine("Straight! :D");
        // shows stuff in the thingy and updates it
        telemetry.addLine("cam is done! :D");
        telemetry.addLine("scannin");
        telemetry.addLine("waiting to start");
        telemetry.update();

        // Scan during initilizanig
        while (!isStarted() && !isStopRequested()) {
            List<AprilTagDetection> detections = vision.scanAprilTags();

            telemetry.addData("Tags Detected", detections.size());
            int singleTags = 0;
            int clusters = 0;
            for (AprilTagDetection detection : detections) {
                // checks if is one tag
                if (detection instanceof AprilTagSingleDetection) {
                    AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
                    telemetry.addData("AprilTag", "ID: " + single.id);
                    singleTags++;
                }
                // checks if cluser
                else if (detection instanceof AprilTagClusterDetection) {
                    AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
                    telemetry.addData("Tag Cluster", cluster.metadata.name);
                    clusters++;
                }
            }
            telemetry.addData("GURUVINYA", clusters);
            // show the tag amounts
            telemetry.addData("Single Tags", singleTags);
            telemetry.addData("Clusters", clusters);
            telemetry.update();
            sleep(50);
        }
        // you wont beilive what this function does......
        waitForStart();
        // keep scanning!!!!
        while (opModeIsActive()) {
            List<AprilTagDetection> detections = vision.scanAprilTags();
            telemetry.addData("Tags Detected", detections.size());
            int singleTags = 0;
            int clusters = 0;
            for (AprilTagDetection detection : detections) {
                // checks if is one tag
                if (detection instanceof AprilTagSingleDetection) {
                    AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
                    telemetry.addData("AprilTag", "ID: " + single.id);
                    singleTags++;
                }
                // checks if cluser
                else if (detection instanceof AprilTagClusterDetection) {
                    AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
                    telemetry.addData("Tag Cluster", cluster.metadata.name);
                    clusters++;
                }
            }
            telemetry.addData("Camy State", vision.getCameraState());

            telemetry.addData("GURUVINYA", clusters);
            // show the tag amounts
            telemetry.addData("Single Tags", singleTags);
            telemetry.addData("Clusters", clusters);
            telemetry.update();
            sleep(20);
        }
        vision.closeVisionPortal();
    }


}

