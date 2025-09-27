function genderGraph(data) {
		 var a = [];
				                var male = [];
				                var female = [];
				                var male1 = [];
				                var female1 = [];
				                for (var i = 0; i < data.length; i++) {
				                    a.push(data[i].createdDate);
				                    male.push(parseInt(data[i].gender));
				                    female.push(parseInt(data[i].age));
				                     if(data[i].gender==male){
				                    	male1="Male";
				                    }
				                    else{
						                    female1="Female";
				                    } 
				                }
 				Highcharts.chart('Progress', {
				                        chart: {
				                            type: 'areaspline'
				                        },
				                        title: {
				                            text: 'Average fruit consumption during one week'
				                        },
				                        legend: {
				                            layout: 'vertical',
				                            align: 'left',
				                            verticalAlign: 'top',
				                            x: 150,
				                            y: 100,
				                            floating: true,
				                            borderWidth: 1,
				                            backgroundColor: Highcharts.defaultOptions.legend.backgroundColor || '#FFFFFF'
				                        },
				                        xAxis: {
				                            categories: a,	                            
				                            plotBands: [{ // visualize the weekend
				                                from: 4.5,
				                                to: 6.5,
				                                
				                                color: 'rgba(68, 170, 213, .2)'
				                            }]
				                        
				                        },
				                        yAxis: {
				                            title: {
				                                text: 'Fruit units'
				                            },
				                        
				                        },
				                        exporting: {
				                            enabled: false
				                        },
				                        tooltip: {
				                            shared: true,
				                            valueSuffix: ' '
				                        },
				                        credits: {
				                            enabled: false
				                        },
				                        plotOptions: {
				                            areaspline: {
				                                fillOpacity: 0.5
				                            }
				                        },
				                        series: [{
				                            name: 'Male',
				                            data: male,
				                            cursor: 'pointer',
				                            point: {
				                                events: {
				                                    click: function(oEvent) {
				                                        genderNoPatientFun(this.category,male1)
				                                    }
				                                }
				                            }
				                        }, {
				                            name: 'Female',
				                            data: female,
				                            cursor: 'pointer',
				                            point: {
				                                events: {
				                                    click: function(oEvent) {
				                                        genderNoPatientFun(this.category,female1)
				                                    }
				                                }
				                            }
				                        }]
				                    });
}
function genderGraphDrilldown(data) {
                var datalist = [];
   for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas1 = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas1.push(data[i].area);
                    datalist.push(data1)

                    Highcharts.chart('Progressdrilldwn', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas1,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        genderPatientNoagGrid(this.name, datas1)
                                    }
                                }
                            }
                        }]
                    });
                }
}
function agewiseGraph(data,fromDate, toDate) {
                         var age = [];
	                var count = [];
	                for (var i = 0; i < data.length; i++) {
	                    age.push(data[i].age);
	                    count.push(parseInt(data[i].counter));
	                }

	                Highcharts.chart('agewise_health', {
	                    chart: {
	                        type: 'bar'
	                    },
	                    title: {
	                        text: ''
	                    },
	                    exporting: {
	                        enabled: false
	                    },
	                    subtitle: {
	                        text: ''
	                    },
	                    xAxis: {
	                        categories: age,
	                        title: {
	                            text: null
	                        }
	                    },
	                    yAxis: {
	                        min: 0,
	                        title: {
	                            text: 'Population (millions)',
	                            align: 'high'
	                        },
	                        labels: {
	                            overflow: 'justify'
	                        }
	                    },
	                    tooltip: {
	                        valueSuffix: ' '
	                    },
	                    plotOptions: {
	                        bar: {
	                            dataLabels: {
	                                enabled: true
	                            }
	                        }
	                    },
	                    legend: {
	                        layout: 'vertical',
	                        align: 'right',
	                        verticalAlign: 'top',
	                        x: -40,
	                        y: 80,
	                        floating: true,
	                        borderWidth: 1,
	                        backgroundColor: Highcharts.defaultOptions.legend.backgroundColor || '#FFFFFF',
	                        shadow: true
	                    },
	                    credits: {
	                        enabled: false
	                    },
	                    series: [{
	                        name: ' ',
	                        data: count,
	                        cursor: 'pointer',
	                        point: {
	                            events: {
	                                click: function(oEvent) {
	                                    ageWiseHealth(this.category,fromDate, toDate)
	                                }
	                            }
	                        }
	                    }]
	                });
}

function agewisedownGraph(data,fromDate, toDate) {
                         var datalist = [];
                for (var i = 0; i < data.length; i++) {
var datas=[];
                    var data1 = [];
                    data1.push(data[i].counter);
                    data1.push(parseInt(data[i].area));
 datas.push(data[i].gender);
                    datalist.push(data1)
                    Highcharts.chart('agewise_healthdrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            innerSize: '50%',
  							name: datas,
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        ageWiseStatusGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });

                }
}
function areawiseGraph(data,fromDate, toDate) {
	
                         var area = [];
	                var count = [];
				if (data.length == 0) {
                    var chart = Highcharts.chart('screening', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
	                for (var i = 0; i < data.length; i++) {
	                    if (data[i].area != null && data[i].area != "") {
	                        area.push(data[i].area);
	                        count.push(parseInt(data[i].counter));
	                    }
	                }
	                Highcharts.chart('screening', {

	                    chart: {
	                        type: 'column',
	                        backgroundColor: 'transparent'
	                    },

	                    title: {
	                        text: ''
	                    },

	                    xAxis: {
	                        categories: area
	                    },

	                    yAxis: {
	                        allowDecimals: false,
	                        min: 0,
	                        title: {
	                            text: 'Number of fruits'
	                        }
	                    },

	                    tooltip: {
	                        pointFormat: '<span>{series.name}</span>: <b>{point.y}</b><br/>',
	                        shared: true
	                    },

	                    plotOptions: {
	                        column: {
	                            stacking: 'normal'
	                        }
	                    },

	                    credits: {
	                        enabled: false
	                    },
	                    exporting: {
	                        enabled: false
	                    },

	                    series: [{
	                            name: 'Health Checkup',
	                            color: '#4AAAF5',
	                            pointWidth: 15,
	                            data: count,
	                            stack: 'Male',
	                            cursor: 'pointer',
	                            point: {
	                                events: {
	                                    click: function(oEvent) {
	                                        areaHealthChkFun(this.category,fromDate, toDate)
	                                    }
	                                }
	                            }
	                        }
	                    ]
	                });
}
}

/*function areawisedownGraph(data,fromDate, toDate) {
              var datalist = [];
                for (var i = 0; i < data.length; i++) {

                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('arawiseHealthChkup', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        arawiseHealthChkupagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}*/
function diseasemalefemlaeGraph(data,fromDate, toDate) {
                var a = [];
	                for (var i = 0; i < data.length; i++) {
	                    a.push(data[i].testGroup);
	                }
	                var unique = a.filter((item, i, ar) => ar.indexOf(item) === i);
	             
	                var male = [];
	                var female = [];
	                var gender1 = "";
	                var gender2 = "";
	                for (var i = 0; i < data.length; i++) {
	                    for (var j = 0; j < unique.length; j++) {
	                     
	                        if (unique[j] == data[i].testGroup && data[i].gender == "Male") {
	                            male.push(parseInt(data[i].counter))
	                            gender1 = data[i].gender;
	                        }
	                        if (unique[j] == data[i].testGroup && data[i].gender == "Female") {
	                            female.push(parseInt(data[i].counter))
	                            gender2 = data[i].gender;
	                        }
	                    }
	                }
	                Highcharts.chart('Disease', {
	                    chart: {
	                        backgroundColor: 'transparent',
	                        type: 'column'
	                    },
	                    title: {
	                        text: ''
	                    },

	                    xAxis: {
	                        categories: a,
	                        crosshair: true
	                    },
	                    yAxis: {
	                        min: 0,
	                        title: {
	                            text: '(mm)'
	                        }
	                    },
	                    tooltip: {
	                        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
	                        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
	                            '<td style="padding:0"><b>{point.y} </b></td></tr>',
	                        footerFormat: '</table>',
	                        shared: true,
	                        useHTML: true
	                    },
	                    plotOptions: {
	                        column: {
	                            pointPadding: 0.2,
	                            borderWidth: 0
	                        }
	                    },

	                    credits: {
	                        enabled: false
	                    },
	                    exporting: {
	                        enabled: false
	                    },

	                    series: [{
	                        name: 'Male',
	                        color: '#e78d05',
	                        data: male,
	                        cursor: 'pointer',
	                        point: {
	                            events: {
	                                click: function(oEvent) {
	                                    diseasemaleDrilldown(this.category, gender1,fromDate, toDate)
	                                }
	                            }
	                        }

	                    }, {
	                        name: 'Female',
	                        color: '#18af7e',
	                        data: female,
	                        cursor: 'pointer',
	                        point: {
	                            events: {
	                                click: function(oEvent) {
	                                    diseasemaleDrilldown(this.category, gender2,fromDate, toDate)
	                                }
	                            }
	                        }

	                    }]
	                });
}

function diseasedownGraph(data,fromDate, toDate) {
       
                var datalist = [];

                for (var i = 0; i < data.length; i++) {

                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    data1.push(data[i].riskStatus);
                    datalist.push(data1)
                    datas.push(data[i].riskStatus);
                    Highcharts.chart('Diseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                           name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        diseaseWiseAggrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
function highRiskGraph(data,fromDate, toDate) {
         var area = [];
	                var count = [];
	                for (var i = 0; i < data.length; i++) {
	                    if (data[i].phc != null && data[i].phc != "") {
	                        area.push(data[i].phc);
	                        count.push(parseInt(data[i].counter));
	                    }

	                }
	                Highcharts.chart('highriskdata', {

	                    chart: {
	                        type: 'column',
	                        backgroundColor: 'transparent'
	                    },

	                    title: {
	                        text: ''
	                    },

	                    xAxis: {
	                        categories: area
	                    },

	                    yAxis: {
	                        allowDecimals: false,
	                        min: 0,
	                        title: {
	                            text: 'Number of fruits'
	                        }
	                    },

	                    tooltip: {
	                        pointFormat: '<span>{series.name}</span>: <b>{point.y}</b><br/>',
	                        shared: true
	                    },

	                    plotOptions: {
	                        column: {
	                            stacking: 'normal'
	                        }
	                    },

	                    credits: {
	                        enabled: false
	                    },
	                    exporting: {
	                        enabled: false
	                    },

	                    series: [{
	                            name: 'Health Checkup',
	                            color: '#4AAAF5',
	                            pointWidth: 15,
	                            data: count,
	                            stack: 'Male',
	                            cursor: 'pointer',
	                            point: {
	                                events: {
	                                    click: function(oEvent) {
	                                        highRiskDrldownFun(this.category,fromDate, toDate)
	                                    }
	                                }
	                            }
	                        }

	                    ]
	                });
}

function highrskdownGraph(data,fromDate, toDate) {
           var datalist = [];
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('highriskdatadrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        highriskDataagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
function bpGraph(data,fromDate, toDate) {
       var datalist = [];
		if (data.length == 0) {
                    var chart = Highcharts.chart('bp', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
      
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)

                        Highcharts.chart('bp', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,

                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            bpDrldownFun(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });

                    }   
	}           
}

function testWiseGraph(data,fromDate, toDate) {
              var disese = [];
	                for (var i = 0; i < data.length; i++) {
	                    disese.push(data[i].testGroup);
	                }


	                var count = [];

	                for (var i = 0; i < data.length; i++) {
	                    count.push(parseInt(data[i].counter));
	                }
	                /*diseasewisetotal*/

	                Highcharts.chart('diseasewisetotal', {
	                    chart: {
	                        type: 'column'
	                    },
	                    title: {
	                        text: ''
	                    },
	                    subtitle: {
	                        text: ''
	                    },
	                    credits: {
	                        enabled: false
	                    },
	                    exporting: {
	                        enabled: false
	                    },
	                    xAxis: {
	                        categories: disese,
	                        crosshair: true
	                    },
	                    yAxis: {
	                        min: 0,
	                        title: {
	                            text: ''
	                        }
	                    },
	                    tooltip: {
	                        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
	                        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
	                            '<td style="padding:0"><b>{point.y:1f} </b></td></tr>',
	                        footerFormat: '</table>',
	                        shared: true,
	                        useHTML: true
	                    },
	                    plotOptions: {
	                        column: {
	                            pointPadding: 0.2,
	                            borderWidth: 0
	                        }
	                    },
	                    series: [{
	                        name: 'Disease',
	                        color: '#4AAAF5',
	                        pointWidth: 15,
	                        data: count,
	                        stack: 'Male',
	                        cursor: 'pointer',
	                        point: {
	                            events: {
	                                click: function(oEvent) {
	                                    testWiseHealthChkupDrldown(this.category,fromDate, toDate)
	                                }
	                            }
	                        }
	                    }]
	                });
}

function testwisedownGraph(data,fromDate, toDate) {
         var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('diseasewisetotaldrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('diseasewisetotaldrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        testWiseHealthChkupagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function toptrendingGraph(data,fromDate, toDate) {
          var testGroup = [];
	                var count = [];
	                for (var i = 0; i < data.length; i++) {
	                    testGroup.push(data[i].testGroup);
	                    count.push(parseFloat(data[i].counter));
	                }
	                Highcharts.chart('toptrendingdisease', {
	                    chart: {
	                        type: 'bar',
	                        backgroundColor: 'transparent',
	                        color: 'black',
	                    },
	                    title: {
	                        text: ''
	                    },
	                    exporting: {
	                        enabled: false
	                    },
	                    credits: {
	                        enabled: false
	                    },
	                    xAxis: {
	                        categories: testGroup,
	                        title: {
	                            text: null
	                        }

	                    },
	                    yAxis: {
	                        min: 0,
	                        color: 'black',
	                        gridLineWidth: 0,
	                        title: {
	                            text: '',
	                            align: 'high'
	                        },
	                        labels: {
	                            format: '{value}'
	                        }
	                    },
	                    tooltip: {
	                        valueSuffix: ' '
	                    },
	                    plotOptions: {
	                        bar: {
	                            dataLabels: {
	                                enabled: true
	                            }
	                        }
	                    },


	                    series: [{
	                            colorByPoint: false,
	                            showInLegend: false,
	                            colorByPoint: true,
	                            dataLabels: {
	                                enabled: true,
	                                format: '{point.y:.1f}%'
	                            },
	                            data: count,
	                            cursor: 'pointer',
	                            point: {
	                                events: {
	                                    click: function(oEvent) {
	                                        topTrendingDiseaseDrilldownFun(this.category,fromDate, toDate)
	                                    }
	                                }
	                            }
	                        }

	                    ]
	                });
}

function toptrendingdownGraph(data,fromDate, toDate) {
            var datalist = [];
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('toptrendingdiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        topTrendingagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
function bpdownGraph(data,fromDate, toDate) {
              var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('bpdrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('bpdrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        totalBpagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function bmiGraph(data,fromDate, toDate) {
     var datalist = [];
                      if (data.length == 0) {

                    var chart = Highcharts.chart('hcpie', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('hcpie', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            bmiDrldownFun(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });

                    
                }
}
                  
}

function bmidownGraph(data,fromDate, toDate) {
                 var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('bmidrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('bmidrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        totalBmiagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function cardioVascularGraph(data,fromDate, toDate) {
        var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('cardioVasDisease', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {

                    var data1 = {};

                    data1.name = data[i].testGroup;
                    if (data[i].testGroup == 'Normal') {
                        data1.color = '#90ed7d';
                    }
                    data1.y = parseInt(data[i].counter);
                    datalist.push(data1)
                }
                Highcharts.chart('cardioVasDisease', {
                    chart: {
                        plotBackgroundColor: null,
                        plotBorderWidth: 0,
                        plotShadow: false
                    },
                    title: {
                        text: '',
                        align: 'center',
                        verticalAlign: 'middle',
                        y: 60
                    },
                    exporting: {
                        enabled: false
                    },
                    credits: {
                        enabled: false
                    },
                    tooltip: {
                        pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                    },
                    accessibility: {
                        point: {
                            valueSuffix: '%'
                        }
                    },
                    plotOptions: {
                        pie: {
                            showInLegend: true,
                            dataLabels: {
                                allowPointSelect: true,
                                enabled: false,
                                distance: -50,
                                style: {
                                    fontWeight: 'bold',
                                    color: 'white',
                                    textShadow: false,
                                    textOutline: false,
                                }
                            },
                            startAngle: 180,
                            endAngle: 90,
                            center: ['50%', '50%'],
                            size: '100%'
                        }
                    },
                    series: [{
                        type: 'pie',
                        name: '%Value',
                        innerSize: '50%',
                        data: datalist,
                        cursor: 'pointer',
                        point: {
                            events: {
                                click: function(oEvent) {
                                    cardioDrldownFun(this.name,fromDate, toDate)
                                }
                            }
                        }
                    }]
                });


                  }   
}

function cardiodownGraph(data,fromDate, toDate) {
                  var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('cardioVasDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('cardioVasDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        totalCardioagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}

function coronaryGraph(data,fromDate, toDate) {
      var datalist = [];
                      if (data.length == 0) {

                    var chart = Highcharts.chart('coronaryHdisease', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('coronaryHdisease', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            coronaryDrldownFun(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });
}
                    }
                     
}

function coronarydownGraph(data,fromDate, toDate) {
                  var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('coronaryHdiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('coronaryHdiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        totalCoronaryagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}

function heartGraph(data,fromDate, toDate) {
        var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('heartDisease', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {

                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('heartDisease', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            heartDiseaseDrilldwn(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });

                    }
}
                     
}

function heartdownGraph(data,fromDate, toDate) {
                 var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('heartDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('heartDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        heartDiseaseagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function kidneyGraph(data,fromDate, toDate) {
              var datalist = [];
                   if (data.length == 0) {

                    var chart = Highcharts.chart('kidneyDisease', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)

                        Highcharts.chart('kidneyDisease', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            kidneyDiseaseDrldwn(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });

                    
}
                }
                     
}

function kidneydownGraph(data,fromDate, toDate) {
             var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('kidneyDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('kidneyDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        kidneyDiseaseagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function liverGraph(data,fromDate, toDate) {
             var datalist = [];
                   if (data.length == 0) {

                    var chart = Highcharts.chart('liverDisease', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('liverDisease', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            liverDiseaseDrldwn(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });

                    }
}
                     
}

function liverdownGraph(data,fromDate, toDate) {
              var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('liverDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('liverDiseasedrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        liverDiseaseagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function thyroidGraph(data,fromDate, toDate) {
               var datalist = [];
                    if (data.length == 0) {

                    var chart = Highcharts.chart('thyroid', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)

                       Highcharts.chart('thyroid', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            thyroidDiseaseDrldwn(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });
}

                    }      
}

function thyroiddownGraph(data,fromDate, toDate) {
      var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('thyroiddrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('thyroiddrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        thyroidDiseaseagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}
function sugarGraph(data) {
                    var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('sugar', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('sugar', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>',
                                style: {
                                    fontFamily: 'Bonbon',
                                    textTransform: 'Uppercase',
                                }
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            genderSugarDrilldown(this.name)
                                        }
                                    }
                                }
                            }]
                        });
                    }
}        
}

/*function sugardownGraph(data) {
   var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('sugardrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].riskStatus));
                    datas.push(data[i].counter);
                    datalist.push(data1)
                    Highcharts.chart('sugardrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        getSugaragGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                }
}
}*/
function myelomaGraph(data,fromDate, toDate) {
	 var datalist = [];
	        if (data.length == 0) {

                    var chart = Highcharts.chart('myeloma', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('myeloma', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>',
                                style: {
                                    fontFamily: 'Bonbon',
                                    textTransform: 'Uppercase',
                                }
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            genderMyelomaDrilldown(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });
                    } 
}             
}

function myelomadrilldownGraph(data,fromDate, toDate) {
     var datalist = [];
    
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('myelomadrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        getMyelomaGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                
}
}
function malnutritionGraph(data,fromDate, toDate) {
                var datalist = [];
             if (data.length == 0) {

                    var chart = Highcharts.chart('malnutrition', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                    for (var i = 0; i < data.length; i++) {
                        var data1 = [];
                        data1.push(data[i].testGroup);
                        data1.push(parseInt(data[i].counter));
                        datalist.push(data1)
                        Highcharts.chart('malnutrition', {
                            chart: {
                                plotBackgroundColor: null,
                                plotBorderWidth: 0,
                                plotShadow: false
                            },
                            title: {
                                text: '',
                                align: 'center',
                                verticalAlign: 'middle',
                                y: 60
                            },
                            exporting: {
                                enabled: false
                            },
                            credits: {
                                enabled: false
                            },
                            tooltip: {
                                pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>',
                                style: {
                                    fontFamily: 'Bonbon',
                                    textTransform: 'Uppercase',
                                }
                            },
                            accessibility: {
                                point: {
                                    valueSuffix: '%'
                                }
                            },
                            plotOptions: {
                                pie: {
                                    showInLegend: true,
                                    dataLabels: {
                                        allowPointSelect: true,
                                        enabled: false,
                                        distance: -50,
                                        style: {
                                            fontWeight: 'bold',
                                            color: 'white',
                                            textShadow: false,
                                            textOutline: false,
                                        }
                                    },
                                    startAngle: 180,
                                    endAngle: 90,
                                    center: ['50%', '50%'],
                                    size: '100%'
                                }
                            },
                            series: [{
                                type: 'pie',
                                name: '%Value',
                                innerSize: '50%',
                                data: datalist,
                                cursor: 'pointer',
                                point: {
                                    events: {
                                        click: function(oEvent) {
                                            gendermalnutritionDrilldown(this.name,fromDate, toDate)
                                        }
                                    }
                                }
                            }]
                        });
                    }
                }
            
              
}

function malnutritiondrilldownGraph(data,fromDate, toDate) {
	
    var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('malnutritiondrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('malnutritiondrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        getMalnutritionagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                
                }  
}   
}

function dehydrationGraph(data,fromDate, toDate) {
                  var datalist = [];
                if (data.length == 0) {

                    var chart = Highcharts.chart('dehydration', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                  for (var i = 0; i < data.length; i++) {

                      var data1 = [];
                      data1.push(data[i].testGroup);
                      data1.push(parseInt(data[i].counter));
                      datalist.push(data1)
                      Highcharts.chart('dehydration', {
                          chart: {
                              plotBackgroundColor: null,
                              plotBorderWidth: 0,
                              plotShadow: false
                          },
                          title: {
                              text: '',
                              align: 'center',
                              verticalAlign: 'middle',
                              y: 60
                          },
                          exporting: {
                              enabled: false
                          },
                          credits: {
                              enabled: false
                          },
                          tooltip: {
                              pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>',
                              style: {
                                  fontFamily: 'Bonbon',
                                  textTransform: 'Uppercase',
                              }
                          },
                          accessibility: {
                              point: {
                                  valueSuffix: '%'
                              }
                          },
                          plotOptions: {
                              pie: {
                                  showInLegend: true,
                                  dataLabels: {
                                      allowPointSelect: true,
                                      enabled: false,
                                      distance: -50,
                                      style: {
                                          fontWeight: 'bold',
                                          color: 'white',
                                          textShadow: false,
                                          textOutline: false,
                                      }
                                  },
                                  startAngle: 180,
                                  endAngle: 90,
                                  center: ['50%', '50%'],
                                  size: '100%'
                              }
                          },
                          series: [{
                              type: 'pie',
                              name: '%Value',
                              innerSize: '50%',
                              data: datalist,
                              cursor: 'pointer',
                              point: {
                                  events: {
                                      click: function(oEvent) {
                                          dehydrationDrilldown(this.name,fromDate, toDate)
                                      }
                                  }
                              }
                          }]
                      });
                  }
}
              
}

function dehydrationdrilldownGraph(data,fromDate, toDate) {
    var datalist = [];
       if (data.length == 0) {

                    var chart = Highcharts.chart('dehydrationdrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: null,
                            plotShadow: false
                        },
                        title: {
                            text: ''
                        },
                        series: [{
                            type: 'pie',
                            name: 'Random data',
                            data: []
                        }]
                    });
                } else {
                for (var i = 0; i < data.length; i++) {
                    var data1 = [];
                    var datas = [];
                    data1.push(data[i].gender);
                    data1.push(parseInt(data[i].counter));
                    datas.push(data[i].area);
                    datalist.push(data1)
                    Highcharts.chart('dehydrationdrilldown', {
                        chart: {
                            plotBackgroundColor: null,
                            plotBorderWidth: 0,
                            plotShadow: false
                        },
                        title: {
                            text: '',
                            align: 'center',
                            verticalAlign: 'middle',
                            y: 60
                        },
                        exporting: {
                            enabled: false
                        },
                        credits: {
                            enabled: false
                        },
                        tooltip: {
                            pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
                        },
                        accessibility: {
                            point: {
                                valueSuffix: '%'
                            }
                        },
                        plotOptions: {
                            pie: {
                                showInLegend: true,
                                dataLabels: {
                                    allowPointSelect: true,
                                    enabled: false,
                                    distance: -50,
                                    style: {
                                        fontWeight: 'bold',
                                        color: 'white',
                                        textShadow: false,
                                        textOutline: false,
                                    }
                                },
                                startAngle: 180,
                                endAngle: 90,
                                center: ['50%', '50%'],
                                size: '100%'
                            }
                        },
                        series: [{
                            type: 'pie',
                            name: datas,
                            innerSize: '50%',
                            data: datalist,
                            cursor: 'pointer',
                            point: {
                                events: {
                                    click: function(oEvent) {
                                        getDehydrationagGrid(this.name, datas,fromDate, toDate)
                                    }
                                }
                            }
                        }]
                    });
                } 
}    
}
