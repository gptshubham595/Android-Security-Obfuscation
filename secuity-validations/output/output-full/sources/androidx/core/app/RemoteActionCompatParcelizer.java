package androidx.core.app;

import a3.b;
import a3.c;
import a3.d;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d dVarG = remoteActionCompat.f154a;
        boolean z4 = true;
        if (bVar.e(1)) {
            dVarG = bVar.g();
        }
        remoteActionCompat.f154a = (IconCompat) dVarG;
        CharSequence charSequence = remoteActionCompat.f155b;
        if (bVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f47e);
        }
        remoteActionCompat.f155b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f156c;
        if (bVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f47e);
        }
        remoteActionCompat.f156c = charSequence2;
        remoteActionCompat.f157d = (PendingIntent) bVar.f(remoteActionCompat.f157d, 4);
        boolean z5 = remoteActionCompat.f158e;
        if (bVar.e(5)) {
            z5 = ((c) bVar).f47e.readInt() != 0;
        }
        remoteActionCompat.f158e = z5;
        boolean z6 = remoteActionCompat.f159f;
        if (!bVar.e(6)) {
            z4 = z6;
        } else if (((c) bVar).f47e.readInt() == 0) {
            z4 = false;
        }
        remoteActionCompat.f159f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b bVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f154a;
        bVar.h(1);
        bVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f155b;
        bVar.h(2);
        Parcel parcel = ((c) bVar).f47e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f156c;
        bVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f157d;
        bVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z4 = remoteActionCompat.f158e;
        bVar.h(5);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = remoteActionCompat.f159f;
        bVar.h(6);
        parcel.writeInt(z5 ? 1 : 0);
    }
}
