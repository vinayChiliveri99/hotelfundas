package com.example.demo.annotations;

import java.lang.annotation.*;

@Target(ElementType.METHOD) // This annotation can only be used on methods
@Retention(RetentionPolicy.RUNTIME) // The annotation is available at runtime
public @interface TrackTime {
}
