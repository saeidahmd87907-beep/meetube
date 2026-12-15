    /**
     * Called by the live Shorts player. Refresh the hidden feed in the background; do not
     * launch another Activity or clear the current player's surface. The first fresh result
     * is handed directly to the existing player as soon as the feed callback arrives.
     */
    public static boolean refreshShortsFeedFromPlayer() {
        MobileBrowseActivity browse = sLive.get();
        // Only claim the refresh was handled when this Browse instance still owns the Shorts feed.
        // Previously the checks ran inside the posted Runnable, so the caller was told "handled"
        // even when the Runnable immediately returned. That left the refresh button with no action.
        if (browse == null || browse.isFinishing() || browse.isDestroyed()
                || browse.mCurrentSectionId != MediaGroup.TYPE_SHORTS || browse.mYouShowing) {
            return false;
        }
        browse.runOnUiThread(() -> {
            if (browse.isFinishing() || browse.isDestroyed()
                    || browse.mCurrentSectionId != MediaGroup.TYPE_SHORTS || browse.mYouShowing) {
                return;
            }
            browse.mShortsRefreshFromPlayer = true;
            browse.refreshFeed();
        });
        return true;
    }

    /**
     * MEETUBE(search nav): fills {@code bar} with Browse's tabs (Search lit) and wires a tap on one