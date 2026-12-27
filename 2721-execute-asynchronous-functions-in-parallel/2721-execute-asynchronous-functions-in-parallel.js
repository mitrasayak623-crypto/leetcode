var promiseAll = function(functions) {
    return new Promise((resolve, reject) => {
        const result = [];
        let completed = 0;

        if (functions.length === 0) {
            resolve(result);
            return;
        }

        functions.forEach((fn, index) => {
            fn().then(value => {
                result[index] = value;
                completed++;

                if (completed === functions.length) {
                    resolve(result);
                }
            }).catch(reject);
        });
    });
};