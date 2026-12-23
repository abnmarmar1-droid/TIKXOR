/*
 * Copyright 2026 Hushfeed contributors
 * https://github.com/SysAdminDoc/hushfeed
 */
package app.morphe.extension.tiktok.settings;

import app.morphe.extension.shared.settings.Setting;
import app.morphe.extension.tiktok.featuregatelab.FeatureGateLabStore;
import app.morphe.extension.tiktok.privacy.DeviceIdentity;
import app.morphe.extension.tiktok.settings.preference.ReleaseNotes;

import java.util.Arrays;

/**
 * TikTok's own recovery from crashes at launch. On the third launch crash in a row it deletes
 * every preferences file whose name isn't on its keep-list, and TIKXOR's weren't on it: a crash
 * loop erased every setting and the Lab's rules one start before TIKXOR's safe mode could
 * pause anything.
 *
 * <p>This runs where TikTok builds that list, which can be inside its crash handler and before
 * TIKXOR has a context, so it touches nothing but the array it is given. The names are
 * compile-time constants, and reading them loads none of the classes they come from.
 */
public final class LaunchCrashCleanup {
    /** Every preferences file TIKXOR writes. A new one belongs here as well. */
    static final String[] TIKXOR_FILES = {
            Setting.PREFERENCES_NAME,
            FeatureGateLabStore.PREFS_NAME,
            ReleaseNotes.PREFS_NAME,
            DeviceIdentity.PREFERENCES,
            app.morphe.extension.tiktok.inbox.GroupChats.PREFS_NAME,
            app.morphe.extension.tiktok.comment.StickerRecents.PREFS_NAME,
            app.morphe.extension.tiktok.settings.preference.NewSettingDots.FILE,
            app.morphe.extension.tiktok.ghostmode.StoryReads.PREFS_NAME,
            app.morphe.extension.tiktok.playback.PictureInPicture.STATE,
            app.morphe.extension.tiktok.ghostmode.LocalLikes.PREFS_NAME,
            app.morphe.extension.tiktok.profile.ProfileChanges.PREFS_NAME,
            app.morphe.extension.tiktok.feed.LiteVideoRegion.PREFS_NAME,
            app.morphe.extension.tiktok.inbox.PushDeliveryReport.PREFS_NAME,
            app.morphe.extension.tiktok.offline.OfflineVideoQuality.PREFS_NAME,
            app.morphe.extension.tiktok.offline.OfflineVideoQuality.SIZES_NAME,
            app.morphe.extension.tiktok.inbox.ActivityLog.PREFS_NAME,
            app.morphe.extension.tiktok.inbox.SeenTimes.PREFS_NAME,
            app.morphe.extension.tiktok.inbox.BlockNotices.PREFS_NAME,
            app.morphe.extension.tiktok.download.SavedStickerSaves.PREFS_NAME,
            app.morphe.extension.tiktok.interaction.LikeFollowCount.PREFS_NAME,
            FeedPresets.PREFS_NAME,
            app.morphe.extension.tiktok.download.CreatorArchive.WATCHES_NAME,
            app.morphe.extension.tiktok.download.CreatorArchive.FOLDERS_NAME,
            app.morphe.extension.tiktok.download.VideoStore.PREFS_NAME,
            app.morphe.extension.tiktok.interaction.GestureActions.FAVORITES_PREFS_NAME,
            app.morphe.extension.tiktok.live.TimedLiveService.CHANNEL,
            app.morphe.extension.tiktok.privacy.ProfileViewHistory.PREFS_NAME,
            app.morphe.extension.tiktok.profile.ProfileHistoryShortcuts.PREFS_NAME,
    };

    private LaunchCrashCleanup() {
    }

    /** TikTok's keep-list with TIKXOR's files after it. */
    public static String[] keepTIKXORFiles(String[] kept) {
        if (kept == null) return TIKXOR_FILES.clone();
        String[] joined = Arrays.copyOf(kept, kept.length + TIKXOR_FILES.length);
        System.arraycopy(TIKXOR_FILES, 0, joined, kept.length, TIKXOR_FILES.length);
        return joined;
    }
}
