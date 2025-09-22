package org.logger.utils;

import java.io.*;

public class DeepCopyUtil {

    public static <T> T deepCopy(T original) throws IOException, ClassNotFoundException {
        ByteArrayOutputStream baos=new ByteArrayOutputStream();
        ObjectOutputStream oos=new ObjectOutputStream(baos);

        oos.writeObject(original);
        oos.flush();
        ByteArrayInputStream bais=new ByteArrayInputStream(baos.toByteArray());
        ObjectInputStream ois=new ObjectInputStream(bais);
        T copy= (T) ois.readObject();
        oos.close();
        baos.close();
        ois.close();
        bais.close();
        return  copy;

    }
}
