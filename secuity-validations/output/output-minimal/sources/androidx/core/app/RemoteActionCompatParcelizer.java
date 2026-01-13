package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f965a = (IconCompat) aVar.v(remoteActionCompat.f965a, 1);
        remoteActionCompat.f966b = aVar.l(remoteActionCompat.f966b, 2);
        remoteActionCompat.f967c = aVar.l(remoteActionCompat.f967c, 3);
        remoteActionCompat.f968d = (PendingIntent) aVar.r(remoteActionCompat.f968d, 4);
        remoteActionCompat.f969e = aVar.h(remoteActionCompat.f969e, 5);
        remoteActionCompat.f970f = aVar.h(remoteActionCompat.f970f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f965a, 1);
        aVar.D(remoteActionCompat.f966b, 2);
        aVar.D(remoteActionCompat.f967c, 3);
        aVar.H(remoteActionCompat.f968d, 4);
        aVar.z(remoteActionCompat.f969e, 5);
        aVar.z(remoteActionCompat.f970f, 6);
    }
}
