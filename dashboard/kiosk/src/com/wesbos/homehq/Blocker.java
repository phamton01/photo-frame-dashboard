package com.wesbos.homehq;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;

/**
 * Ad and tracker blocking for the window that shows other sites (recipes and the like). Never used
 * for the dashboard. Only third-party ad, analytics and tracking hosts are listed; a site's own
 * hosts are left alone, so logins and paywalls work as usual. Video files are skipped too: a recipe
 * page autoplays a 1080p video (20+ MB), which a frame can't download and play while staying responsive.
 */
final class Blocker {
  private Blocker() {}

  private static final String[] HOSTS = {
    // ads
    "doubleclick.net", "googlesyndication.com", "googleadservices.com", "adservice.google.com",
    "googletagservices.com", "amazon-adsystem.com", "adnxs.com", "criteo.com", "criteo.net",
    "taboola.com", "outbrain.com", "rubiconproject.com", "pubmatic.com", "openx.net", "casalemedia.com",
    "indexww.com", "bidswitch.net", "adsrvr.org", "moatads.com", "3lift.com", "sharethrough.com",
    "media.net", "yieldmo.com", "teads.tv", "smartadserver.com", "adform.net", "contextweb.com",
    "lijit.com", "sonobi.com", "gumgum.com", "33across.com", "triplelift.com", "id5-sync.com",
    "liadm.com", "rlcdn.com", "agkn.com", "everesttech.net", "mathtag.com", "turn.com",
    "advertising.com", "yahoo.net", "flashtalking.com", "serving-sys.com", "innovid.com",
    "springserve.com", "spotxchange.com", "tremorhub.com", "adsafeprotected.com", "doubleverify.com",
    "zemanta.com", "revcontent.com", "mgid.com", "permutive.com", "permutive.app", "geoedge.be",
    "clean.gg", "confiant-integrations.net", "adlightning.com",
    // analytics and tracking
    "google-analytics.com", "googletagmanager.com", "analytics.google.com", "scorecardresearch.com",
    "chartbeat.com", "chartbeat.net", "quantserve.com", "quantcount.com", "demdex.net", "omtrdc.net",
    "krxd.net", "bluekai.com", "bounceexchange.com", "bouncex.net", "hotjar.com", "fullstory.com",
    "mouseflow.com", "newrelic.com", "nr-data.net", "segment.io", "segment.com", "mixpanel.com",
    "amplitude.com", "heap.io", "heapanalytics.com", "optimizely.com", "branch.io", "app.link",
    "connect.facebook.net", "facebook.net", "ads-twitter.com", "analytics.twitter.com",
    "static.ads-twitter.com", "bat.bing.com", "clarity.ms", "ct.pinterest.com",
    "snap.licdn.com", "px.ads.linkedin.com", "analytics.tiktok.com", "sc-static.net",
    "parsely.com", "parse.ly", "comscore.com", "nielsen.com", "imrworldwide.com",
    "cxense.com", "onesignal.com", "pushwoosh.com", "iterable.com",
  };

  static boolean blocked(Uri u) {
    String host = u == null ? null : u.getHost();
    if (host == null) return false;
    host = host.toLowerCase();
    String path = String.valueOf(u.getPath()).toLowerCase();
    if (path.endsWith(".mp4") || path.endsWith(".m3u8") || path.endsWith(".m4s") || path.endsWith(".ts") || path.endsWith(".webm")) return true;
    for (String h : HOSTS) {
      if (host.equals(h) || host.endsWith("." + h)) return true;
    }
    return false;
  }

  /** An empty answer: the page carries on as if the ad or tracker had nothing to say. */
  static WebResourceResponse empty() {
    return new WebResourceResponse("text/plain", "utf-8", new ByteArrayInputStream(new byte[0]));
  }
}
