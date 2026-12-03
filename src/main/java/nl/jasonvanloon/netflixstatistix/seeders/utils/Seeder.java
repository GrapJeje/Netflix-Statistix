package nl.jasonvanloon.netflixstatistix.seeders.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class Seeder {
    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    public abstract void run();
}